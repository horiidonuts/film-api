package com.horii.film_api.model;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface FavouriteRepository extends MongoRepository<Favourite, String> {
    void deleteByFilmId(int filmId);
}
