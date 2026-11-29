package com.example.backend.dto;

import com.example.backend.model.Place;
import com.example.backend.model.User;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.bson.types.ObjectId;

import java.util.List;

/** A user with `wishlist` populated with full Places. */
public record WishlistView(
        @JsonProperty("_id") String id,
        String name,
        String email,
        List<Place> wishlist,
        List<String> hostedlist,
        @JsonSerialize(contentUsing = ToStringSerializer.class) List<ObjectId> bookedlist) {

    public static WishlistView of(User u, List<Place> places) {
        return new WishlistView(u.getId(), u.getName(), u.getEmail(), places, u.getHostedlist(), u.getBookedlist());
    }
}
