package com.example.backend.controller;

import com.example.backend.dto.PlaceRequest;
import com.example.backend.model.Place;
import com.example.backend.repository.PlaceRepository;
import com.example.backend.service.PlaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class PlaceController {

    private final PlaceRepository places;
    private final PlaceService placeService;

    public PlaceController(PlaceRepository places, PlaceService placeService) {
        this.places = places;
        this.placeService = placeService;
    }

    @PostMapping("/become-a-host")
    public ResponseEntity<Map<String, String>> becomeHost(@RequestBody PlaceRequest req) {
        boolean exists = places.findFirstByNameAndCityAndStateAndCountryAndGuest(
                req.getName(), req.getCity(), req.getState(), req.getCountry(), req.getGuest()).isPresent();
        if (exists) {
            return ResponseEntity.status(500).body(Map.of("message", "Already Exists"));
        }
        Place place = new Place();
        apply(place, req);
        places.save(place);
        return ResponseEntity.ok(Map.of("message", "Hosted Successfully"));
    }

    @PutMapping("/update-a-place/{id}")
    public Place update(@PathVariable String id, @RequestBody PlaceRequest req) {
        Place place = places.findById(id).orElse(null);
        if (place == null) return null;
        apply(place, req);
        return places.save(place);
    }

    @GetMapping("/all-places")
    public List<Place> all(@RequestParam(required = false) String filter) {
        return placeService.findAll(PlaceService.parseFilter(filter));
    }

    @GetMapping("/category/{q}")
    public List<Place> byCategory(@PathVariable String q, @RequestParam(required = false) String filter) {
        return placeService.findByCategory(q, PlaceService.parseFilter(filter));
    }

    @GetMapping("/hosted-places/{email}")
    public List<Place> hosted(@PathVariable String email) {
        return places.findByEmail(email);
    }

    @GetMapping("/place-by-id/{id}")
    public Place byId(@PathVariable String id) {
        return places.findById(id).orElse(null);
    }

    @GetMapping("/search/{q}")
    public List<Place> search(@PathVariable String q, @RequestParam(required = false) String filter) {
        return placeService.search(q, PlaceService.parseFilter(filter));
    }

    /** Copies only the fields present in the request (like mongoose ignoring undefined). */
    private static void apply(Place p, PlaceRequest r) {
        if (r.getHostedBy() != null) p.setHostedBy(r.getHostedBy());
        if (r.getEmail() != null) p.setEmail(r.getEmail());
        if (r.getName() != null) p.setName(r.getName());
        if (r.getCategory() != null) p.setCategory(r.getCategory());
        if (r.getCity() != null) p.setCity(r.getCity());
        if (r.getState() != null) p.setState(r.getState());
        if (r.getCountry() != null) p.setCountry(r.getCountry());
        if (r.getDescription() != null) p.setDescription(r.getDescription());
        if (r.getGuest() != null) p.setGuest(r.getGuest());
        if (r.getBed() != null) p.setBed(r.getBed());
        if (r.getBedroom() != null) p.setBedroom(r.getBedroom());
        if (r.getBathroom() != null) p.setBathroom(r.getBathroom());
        if (r.getPrice() != null) p.setPrice(r.getPrice());
        if (r.getImages() != null) p.setImages(r.getImages());
        if (r.getBenefits() != null) p.setBenefits(r.getBenefits());
    }
}
