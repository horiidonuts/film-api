package com.horii.film_api.dto;

public record FilmSummaryDto(
        int id,
        String title,
        String originalTitle,
        double avgScore,
        String releaseDate,
        String posterUrl
) {
}
