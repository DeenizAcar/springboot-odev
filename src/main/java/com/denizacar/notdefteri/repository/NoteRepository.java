package com.denizacar.notdefteri.repository;

import com.denizacar.notdefteri.model.Note;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Veri erisim katmani. SQL sorgularini Spring Data JPA uretir. */
public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findAllByOrderByIdDesc();
}