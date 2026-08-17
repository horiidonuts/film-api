package com.horii.film_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document(collection = "favourites")
public record Favourite(
        @Id String id,
        @Indexed(unique = true) int filmId,
        String title,
        String originalTitle,
        double avgScore,
        String releaseDate,
        String posterPath,
        Instant addedAt
) {}
