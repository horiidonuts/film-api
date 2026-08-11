package com.horii.film_api.service;

import com.horii.film_api.dto.FilmSummaryDto;
import com.horii.film_api.dto.SearchResultDto;
import com.horii.film_api.tmdb.TmdbSearchResponse;
import com.horii.film_api.tmdb.TmdbFilm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class FilmService {

    private final RestClient restClient;

    public FilmService(
            @Value("${tmdb.base-url}") String baseUrl,
            @Value("${tmdb.token}") String token) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Authorization", "Bearer " + token)
                .build();
        System.out.println("TOKEN UZUNLUK: " + (token == null ? "NULL" : token.length()));
        System.out.println("[" + token + "]");
    }

    public SearchResultDto ara(String sorgu) {
        var answer = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/movie")
                        .queryParam("query", sorgu)
                        .queryParam("language", "tr-TR")
                        .build())
                .retrieve()
                .body(TmdbSearchResponse.class);
        var createdList = answer.results().stream().map(this::transform).toList();

        return new SearchResultDto(
                answer.page(),
                answer.totalPages(),
                answer.totalResults(),
                createdList
        );
    }

    private FilmSummaryDto transform(TmdbFilm film) {
        String posterUrl = film.posterPath() == null
                ? null
                : "https://image.tmdb.org/t/p/w500" + film.posterPath();

        return new FilmSummaryDto(
                film.id(),
                film.title(),
                film.originalTitle(),
                film.voteAverage(),
                film.releaseDate(),
                posterUrl
        );
    }
}
