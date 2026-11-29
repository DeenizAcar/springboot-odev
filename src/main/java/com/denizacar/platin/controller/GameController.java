package com.denizacar.platin.controller;

import com.denizacar.platin.dto.GameView;
import com.denizacar.platin.dto.Stats;
import com.denizacar.platin.model.Game;
import com.denizacar.platin.service.GameService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** HTTP isteklerini karsilayan REST katmani. */
@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping
    public List<GameView> list() {
        return service.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameView create(@Valid @RequestBody Game game) {
        return service.create(game);
    }

    @PostMapping("/{id}/earn")
    public GameView earn(@PathVariable Long id, @RequestParam(defaultValue = "1") int count) {
        return service.earn(id, count);
    }

    @GetMapping("/next")
    public ResponseEntity<GameView> next() {
        return service.nextTarget()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/stats")
    public Stats stats() {
        return service.stats();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}