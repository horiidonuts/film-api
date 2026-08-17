package com.horii.film_api.dto;

import java.util.List;

public record PagedFilmResponse(
        int page,
        int totalPages,
        int totalResults,
        List<FilmSummaryDto> films
    ) {
}
