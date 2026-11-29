package com.example.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/** Body for POST /become-a-host and PUT /update-a-place/{id}. */
@Getter
@Setter
@NoArgsConstructor
public class PlaceRequest {
    @JsonProperty("hosted_by")
    private String hostedBy;
    private String email;
    private String name;
    private String category;
    private String city;
    private String state;
    private String country;
    private String description;
    private Integer guest;
    private Integer bed;
    private Integer bedroom;
    private Integer bathroom;
    private Double price;
    private List<String> images;
    private List<Integer> benefits;
}
