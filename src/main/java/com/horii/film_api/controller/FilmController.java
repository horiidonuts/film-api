package com.horii.film_api.controller;

import com.horii.film_api.dto.FilmDetailDto;
import com.horii.film_api.dto.SearchResultDto;
import com.horii.film_api.service.FilmService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotBlank;

@Validated
@RestController
@RequestMapping("/api/filmler")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping("/ara")
    public ResponseEntity<SearchResultDto> ara(@RequestParam @NotBlank String query) {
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

    @GetMapping("/populer")
    public ResponseEntity<SearchResultDto> populer() {
        var film = filmService.populer();
        return ResponseEntity.ok(film);
    }
}