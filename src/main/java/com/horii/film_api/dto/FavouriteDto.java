package com.horii.film_api.dto;

import java.time.Instant;

public record FavouriteDto(
        int id,
        String title,
        String originalTitle,
        double avgScore,
        String releaseDate,
        String posterUrl,
        Instant addedAt
) {}
