package com.horii.film_api.service;

import com.horii.film_api.dto.FavouriteDto;
import com.horii.film_api.dto.FilmDetailDto;
import com.horii.film_api.model.Favourite;
import com.horii.film_api.model.FavouriteRepository;
import com.horii.film_api.service.FilmService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class FavouriteService {

    private final FavouriteRepository repository;
    private final FilmService filmService;

    public FavouriteService(FavouriteRepository repository, FilmService filmService) {
        this.repository = repository;
        this.filmService = filmService;
    }

    public FavouriteDto add(int id) {
        var film = filmService.detail(id);
        var favourite = transformDetailtoFav(film);
        var saved = repository.save(favourite);

        return transformFavToFavDto(saved);
    }

    public List<FavouriteDto> list() {
        var favourites = repository.findAll();

        return favourites.stream()
                .map(this::transformFavToFavDto)
                .toList();
    }

    public void delete(int filmId) {
        repository.deleteByFilmId(filmId);
    }

    public FavouriteDto transformFavToFavDto(Favourite fav) {
        String posterUrl = fav.posterPath() == null
                ? null
                : "https://image.tmdb.org/t/p/w500" + fav.posterPath();

        return new FavouriteDto(
                fav.filmId(),
                fav.title(),
                fav.originalTitle(),
                fav.avgScore(),
                fav.releaseDate(),
                posterUrl,
                fav.addedAt()
        );
    }

    private Favourite transformDetailtoFav(FilmDetailDto film) {
        return new Favourite(
                null,
                film.id(),
                film.title(),
                film.originalTitle(),
                film.avgScore(),
                film.releaseDate(),
                film.posterPath(),
                Instant.now()
        );
    }
}
