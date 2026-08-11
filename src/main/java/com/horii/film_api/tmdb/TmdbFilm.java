package com.horii.film_api.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record TmdbFilm(
        int id,
        String title,
        @JsonProperty("original_title") String originalTitle,
        @JsonProperty("vote_average") double voteAverage,
        @JsonProperty("release_date") String releaseDate,
        @JsonProperty("poster_path") String posterPath
) {}


