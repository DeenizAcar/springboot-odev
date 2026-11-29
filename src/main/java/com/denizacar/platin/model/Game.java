package com.denizacar.platin.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** GAMES tablosu: bir oyunun kupa ilerlemesi. */
@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @Min(1) @Max(200)
    private int totalTrophies;

    @Min(0)
    private int earnedTrophies;

    @Min(1) @Max(10)
    private int difficulty;   // 1: cok kolay, 10: cok zor

    protected Game() {
    }

    public Game(String title, int totalTrophies, int earnedTrophies, int difficulty) {
        this.title = title;
        this.totalTrophies = totalTrophies;
        this.earnedTrophies = earnedTrophies;
        this.difficulty = difficulty;
    }

    public void addTrophies(int count) {
        this.earnedTrophies += count;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public int getTotalTrophies() { return totalTrophies; }
    public int getEarnedTrophies() { return earnedTrophies; }
    public int getDifficulty() { return difficulty; }
}