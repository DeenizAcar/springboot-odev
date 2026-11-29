package com.denizacar.platin.service;

import com.denizacar.platin.dto.GameView;
import com.denizacar.platin.dto.Stats;
import com.denizacar.platin.model.Game;
import com.denizacar.platin.repository.GameRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Is kurallari bu katmanda. */
@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    /** Yuzdesi yuksek olan oyunlar ustte. */
    public List<GameView> findAll() {
        return repository.findAll().stream()
                .map(GameView::from)
                .sorted(Comparator.comparingInt(GameView::percent).reversed())
                .toList();
    }

    public GameView create(Game request) {
        String title = request.getTitle().trim();
        if (repository.existsByTitleIgnoreCase(title)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Bu oyun zaten kayitli");
        }
        checkLimit(request.getEarnedTrophies(), request.getTotalTrophies());
        Game game = new Game(title, request.getTotalTrophies(),
                request.getEarnedTrophies(), request.getDifficulty());
        return GameView.from(repository.save(game));
    }

    @Transactional
    public GameView earn(Long id, int count) {
        Game game = repository.findById(id).orElseThrow(() -> notFound(id));
        if (count < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kupa sayisi en az 1 olmali");
        }
        checkLimit((long) game.getEarnedTrophies() + count, game.getTotalTrophies());
        game.addTrophies(count);   // transaction bitince veritabanina yazilir
        return GameView.from(game);
    }

    /** Siradaki en kolay platin: (kalan kupa x zorluk) degeri en kucuk oyun. */
    public Optional<GameView> nextTarget() {
        return repository.findAll().stream()
                .map(GameView::from)
                .filter(g -> !g.platinum())
                .min(Comparator.comparingInt(g -> g.remaining() * g.difficulty()));
    }

    public Stats stats() {
        List<GameView> all = findAll();
        return new Stats(all.size(),
                all.stream().filter(GameView::platinum).count(),
                all.stream().mapToInt(GameView::earnedTrophies).sum(),
                all.stream().mapToInt(GameView::totalTrophies).sum());
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw notFound(id);
        }
        repository.deleteById(id);
    }

    private void checkLimit(long earned, int total) {
        if (earned > total) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Kazanilan kupa toplam kupadan fazla olamaz");
        }
    }

    private ResponseStatusException notFound(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Oyun bulunamadi: " + id);
    }
}