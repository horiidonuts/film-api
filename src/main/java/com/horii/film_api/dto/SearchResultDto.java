package com.horii.film_api.dto;

import java.util.List;

public record SearchResultDto(
        int page,
        int totalPages,
        int totalResults,
        List<FilmSummaryDto> films
    ) {
}
