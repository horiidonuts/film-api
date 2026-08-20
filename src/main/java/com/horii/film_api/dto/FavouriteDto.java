package com.horii.film_api.dto;

import java.time.Instant;

public record FavouriteDto(
        int filmId,
        String title,
        String originalTitle,
        double avgScore,
        String releaseDate,
        String posterUrl,
        Instant addedAt
) {}
