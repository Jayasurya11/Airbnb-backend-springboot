package com.example.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "users")
public class User {

    @Id
    @JsonProperty("_id")
    private String id;

    private String name;
    private String email;

    /** BCrypt hash. Never serialized to clients. */
    @JsonIgnore
    private String password;

    @JsonSerialize(contentUsing = ToStringSerializer.class)
    private List<ObjectId> wishlist = new ArrayList<>();

    private List<String> hostedlist = new ArrayList<>();

    @JsonSerialize(contentUsing = ToStringSerializer.class)
    private List<ObjectId> bookedlist = new ArrayList<>();
}
