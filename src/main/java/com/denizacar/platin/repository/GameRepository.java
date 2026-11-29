package com.denizacar.platin.repository;

import com.denizacar.platin.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

/** Veri erisim katmani. Temel SQL sorgularini Spring Data JPA uretir. */
public interface GameRepository extends JpaRepository<Game, Long> {

    boolean existsByTitleIgnoreCase(String title);
}