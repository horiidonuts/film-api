package com.horii.film_api.controller;


import com.horii.film_api.dto.FavouriteDto;
import com.horii.film_api.model.Favourite;
import com.horii.film_api.service.FavouriteService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favourites")
public class FavouriteController {

    private final FavouriteService favouriteService;

    public FavouriteController(FavouriteService favouriteService) {
        this.favouriteService = favouriteService;
    }

    @GetMapping
    public ResponseEntity<List<FavouriteDto>> list() {
        return ResponseEntity.ok(favouriteService.list());
    }

    @PostMapping("/{filmId}")
    public ResponseEntity<FavouriteDto> add (@PathVariable int filmId) {
        var favourite = favouriteService.add(filmId);
        return ResponseEntity.status(HttpStatus.CREATED).body(favourite);
    }

    @DeleteMapping("/{filmId}")
    public ResponseEntity<Void> delete(@PathVariable int filmId) {
        favouriteService.delete(filmId);
        return ResponseEntity.noContent().build();
    }
}
