package com.example.backend.controller;

import com.example.backend.dto.WishlistView;
import com.example.backend.model.Place;
import com.example.backend.model.User;
import com.example.backend.repository.PlaceRepository;
import com.example.backend.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class WishlistController {

    private final UserRepository users;
    private final PlaceRepository places;

    public WishlistController(UserRepository users, PlaceRepository places) {
        this.users = users;
        this.places = places;
    }

    @GetMapping("/get-wish-list/{email}")
    public WishlistView get(@PathVariable String email) {
        User user = users.findFirstByEmail(email).orElse(null);
        if (user == null) return null;

        List<Place> populated = new ArrayList<>();
        for (ObjectId pid : user.getWishlist()) {
            places.findById(pid.toHexString()).ifPresent(populated::add);
        }
        return WishlistView.of(user, populated);
    }

    /** Toggles the place in the user's wishlist and returns the updated user. */
    @PutMapping("/wish-list/{email}/{id}")
    public ResponseEntity<?> toggle(@PathVariable String email, @PathVariable String id) {
        User user = users.findFirstByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No User Exists"));
        }
        ObjectId placeId = new ObjectId(id);
        List<ObjectId> wishlist = new ArrayList<>(user.getWishlist());
        if (!wishlist.remove(placeId)) {
            wishlist.add(placeId);
        }
        user.setWishlist(wishlist);
        return ResponseEntity.ok(users.save(user));
    }
}
