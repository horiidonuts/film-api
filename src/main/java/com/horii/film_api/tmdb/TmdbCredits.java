package com.horii.film_api.tmdb;

import java.util.List;

public record TmdbCredits(
        List<TmdbCastMember> cast
) {}
