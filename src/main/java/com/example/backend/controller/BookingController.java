package com.example.backend.controller;

import com.example.backend.dto.BookingRequest;
import com.example.backend.dto.BookingView;
import com.example.backend.model.Booking;
import com.example.backend.model.Place;
import com.example.backend.model.User;
import com.example.backend.repository.BookingRepository;
import com.example.backend.repository.PlaceRepository;
import com.example.backend.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class BookingController {

    private final UserRepository users;
    private final PlaceRepository places;
    private final BookingRepository bookings;

    public BookingController(UserRepository users, PlaceRepository places, BookingRepository bookings) {
        this.users = users;
        this.places = places;
        this.bookings = bookings;
    }

    @PostMapping("/booking/{email}/{id}")
    public ResponseEntity<?> book(@PathVariable String email,
                                  @PathVariable String id,
                                  @RequestBody BookingRequest req) {
        User user = users.findFirstByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No User Exists"));
        }
        if (req.getSt() == null || req.getEn() == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "st and en are required"));
        }

        Booking booking = new Booking();
        booking.setEmail(email);
        booking.setBooked(new ObjectId(id));
        booking.setStart(req.getSt().format());
        booking.setEnd(req.getEn().format());
        booking.setNights(req.getNights());
        booking = bookings.save(booking);

        List<ObjectId> bookedlist = new ArrayList<>(user.getBookedlist());
        bookedlist.add(new ObjectId(booking.getId()));
        user.setBookedlist(bookedlist);
        return ResponseEntity.ok(users.save(user));
    }

    @GetMapping("/booked-places/{email}")
    public ResponseEntity<?> booked(@PathVariable String email) {
        User user = users.findFirstByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No User Exists"));
        }
        List<BookingView> result = new ArrayList<>();
        for (ObjectId bid : user.getBookedlist()) {
            bookings.findById(bid.toHexString()).ifPresent(b -> {
                Place place = b.getBooked() == null ? null : places.findById(b.getBooked().toHexString()).orElse(null);
                result.add(BookingView.of(b, place));
            });
        }
        return ResponseEntity.ok(Map.of("places", result));
    }
}
