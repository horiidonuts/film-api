package com.horii.film_api.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record TmdbMovieDetail(
        int id,
        String title,
        @JsonProperty("original_title") String originalTitle,
        @JsonProperty("vote_average") double voteAverage,
        @JsonProperty("release_date") String releaseDate,
        @JsonProperty("poster_path") String posterPath,
        @JsonProperty("imdb_id") String imdbId,
        String overview,
        Integer runtime,
        String tagline,
        List<TmdbGenre> genres,
        TmdbCredits credits
) {}
