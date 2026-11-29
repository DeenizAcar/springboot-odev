package com.denizacar.platin.dto;

import com.denizacar.platin.model.Game;

/** Istemciye donen veri: tablodaki alanlar + hesaplanan degerler. */
public record GameView(Long id, String title, int totalTrophies, int earnedTrophies, int difficulty,
                       int remaining, int percent, boolean platinum) {

    public static GameView from(Game g) {
        int remaining = g.getTotalTrophies() - g.getEarnedTrophies();
        int percent = g.getEarnedTrophies() * 100 / g.getTotalTrophies();
        return new GameView(g.getId(), g.getTitle(), g.getTotalTrophies(), g.getEarnedTrophies(),
                g.getDifficulty(), remaining, percent, remaining == 0);
    }
}