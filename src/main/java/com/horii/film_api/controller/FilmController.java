package com.horii.film_api.controller;

import com.horii.film_api.dto.FilmDetailDto;
import com.horii.film_api.dto.SearchResultDto;
import com.horii.film_api.service.FilmService;
import com.horii.film_api.tmdb.TmdbSearchResponse;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/filmler")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/ara")
    public ResponseEntity<SearchResultDto> ara(@RequestParam String query) {
        return ResponseEntity.ok(filmService.ara(query));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmDetailDto> detay(@PathVariable int id){
        var film = filmService.detay(id);
        if (film == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(film);
    }
}