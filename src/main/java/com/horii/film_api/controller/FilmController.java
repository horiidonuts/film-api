package com.horii.film_api.controller;

import com.horii.film_api.dto.FilmDetailDto;
import com.horii.film_api.dto.PagedFilmResponse;
import com.horii.film_api.service.FavouriteService;
import com.horii.film_api.service.FilmService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotBlank;

@Validated
@RestController
@RequestMapping("/api/films")
public class FilmController {

    private final FilmService filmService;
    private final FavouriteService favouriteService;

    public FilmController(FilmService filmService, FavouriteService favouriteService) {
        this.filmService = filmService;
        this.favouriteService = favouriteService;
    }

    @GetMapping("/search")
    public ResponseEntity<PagedFilmResponse> search(@RequestParam @NotBlank String query) {
        return ResponseEntity.ok(filmService.search(query));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmDetailDto> detail(@PathVariable int id){
        var film = filmService.detail(id);
        return ResponseEntity.ok(film);
    }

    @GetMapping("/popular")
    public ResponseEntity<PagedFilmResponse> popular() {
        var film = filmService.popular();
        return ResponseEntity.ok(film);
    }

    @DeleteMapping("/{filmId}")
    public ResponseEntity<Void> delete(@PathVariable int filmId) {
        favouriteService.delete(filmId);
        return ResponseEntity.noContent().build();
    }
}