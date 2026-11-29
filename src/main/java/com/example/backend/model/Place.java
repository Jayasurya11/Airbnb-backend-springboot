package com.example.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "places")
public class Place {

    @Id
    @JsonProperty("_id")
    private String id;

    @Field("hosted_by")
    @JsonProperty("hosted_by")
    private String hostedBy;

    private String email;
    private String name;
    private String category;
    private String description;
    private String city;
    private String state;
    private String country;
    private Double price;
    private List<String> images = new ArrayList<>();
    private List<Integer> benefits = new ArrayList<>();
    private Integer guest;
    private Integer bed;
    private Integer bedroom;
    private Integer bathroom;
}
