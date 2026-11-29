package com.example.backend.dto;

import com.example.backend.model.Booking;
import com.example.backend.model.Place;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A booking with its `booked` field populated with the full Place. */
public record BookingView(
        @JsonProperty("_id") String id,
        String email,
        Place booked,
        String start,
        String end,
        Integer nights) {

    public static BookingView of(Booking b, Place place) {
        return new BookingView(b.getId(), b.getEmail(), place, b.getStart(), b.getEnd(), b.getNights());
    }
}
