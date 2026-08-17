package com.horii.film_api.service;

import com.horii.film_api.dto.CastMemberDto;
import com.horii.film_api.dto.FilmDetailDto;
import com.horii.film_api.dto.FilmSummaryDto;
import com.horii.film_api.dto.PagedFilmResponse;
import com.horii.film_api.tmdb.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class FilmService {

    private final RestClient restClient;
    private final String imageUrl;

    public FilmService(
            @Value("${tmdb.base-url}") String baseUrl,
            @Value("${tmdb.image-base-url}") String imageUrl,
            @Value("${tmdb.token}") String token) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Authorization", "Bearer " + token)
                .build();
        this.imageUrl = imageUrl;
    }

    public PagedFilmResponse search(String sorgu) {
        var answer = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/movie")
                        .queryParam("query", sorgu)
                        .queryParam("language", "tr-TR")
                        .build())
                .retrieve()
                .body(TmdbSearchResponse.class);
        var createdList = answer.results().stream()
                .map(this::transform)
                .toList();

        return new PagedFilmResponse(
                answer.page(),
                answer.totalPages(),
                answer.totalResults(),
                createdList
        );
    }

    private FilmSummaryDto transform(TmdbFilm film) {
        String posterUrl = film.posterPath() == null
                ? null
                : imageUrl + "/w500" + film.posterPath();

        return new FilmSummaryDto(
                film.id(),
                film.title(),
                film.originalTitle(),
                film.voteAverage(),
                film.releaseDate(),
                posterUrl
        );
    }

    private FilmDetailDto transformTmdbDetail(TmdbMovieDetail movieDetail) {
        String posterUrl = movieDetail.posterPath() == null
                ? null
                : imageUrl + "/w500" + movieDetail.posterPath();

        var genreNames = movieDetail.genres().stream()
                .map(TmdbGenre::name)
                .toList();

        var castList = movieDetail.credits().cast().stream()
                .limit(10)
                .map(this::transformCast)
                .toList();

        return new FilmDetailDto(
                movieDetail.id(),
                movieDetail.title(),
                movieDetail.originalTitle(),
                movieDetail.voteAverage(),
                movieDetail.releaseDate(),
                posterUrl,
                movieDetail.posterPath(),
                movieDetail.imdbId(),
                movieDetail.overview(),
                movieDetail.runtime(),
                movieDetail.tagline(),
                genreNames,
                castList
        );
    }

    public FilmDetailDto detail(int id) {
        var answer = restClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/movie/" + id)
                    .queryParam("append_to_response", "credits")
                    .queryParam("language", "tr-TR")
                    .build())
                .retrieve()
                .body(TmdbMovieDetail.class);

        return transformTmdbDetail(answer);
    }

    private CastMemberDto transformCast(TmdbCastMember member) {
        String profileUrl = member.profilePath() == null
                ? null
                : imageUrl + "/w185" + member.profilePath();
        return new CastMemberDto(
                member.name(),
                member.character(),
                profileUrl
        );
    }

    public PagedFilmResponse popular() {
        var answer = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/movie/popular")
                        .queryParam("language", "tr-TR")
                        .build())
                .retrieve()
                .body(TmdbPopularResponse.class);

        var createdList = answer.results().stream()
                .map(this::transform)
                .toList();

        return new PagedFilmResponse(
                answer.page(),
                answer.totalPages(),
                answer.totalResults(),
                createdList
        );
    }
}
