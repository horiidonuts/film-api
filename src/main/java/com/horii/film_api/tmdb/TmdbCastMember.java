package com.horii.film_api.tmdb;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TmdbCastMember(
        int id,
        String name,
        String character,
        @JsonProperty("profile_path") String profilePath,
        int order
) {}
