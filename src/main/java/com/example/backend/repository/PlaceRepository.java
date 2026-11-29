package com.example.backend.repository;

import com.example.backend.model.Place;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PlaceRepository extends MongoRepository<Place, String> {
    Optional<Place> findFirstByNameAndCityAndStateAndCountryAndGuest(
            String name, String city, String state, String country, Integer guest);

    List<Place> findByEmail(String email);
}
