package com.example.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "bookings")
public class Booking {

    @Id
    @JsonProperty("_id")
    private String id;

    private String email;

    /** Id of the booked Place. */
    @JsonSerialize(using = ToStringSerializer.class)
    private ObjectId booked;

    private String start;
    private String end;
    private Integer nights;
}
