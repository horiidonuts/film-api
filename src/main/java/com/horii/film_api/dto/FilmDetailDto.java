package com.horii.film_api.dto;

import java.util.List;

public record FilmDetailDto(
        int id,
        String title,
        String originalTitle,
        double avgScore,
        String releaseDate,
        String posterUrl,
        String posterPath,
        String imdbId,
        String overview,
        Integer runtime,
        String tagline,
        List<String> genres,
        List<CastMemberDto> cast
) {}
