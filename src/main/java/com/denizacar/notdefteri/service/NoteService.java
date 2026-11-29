package com.denizacar.notdefteri.service;

import com.denizacar.notdefteri.model.Note;
import com.denizacar.notdefteri.repository.NoteRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/** Is mantigi katmani. */
@Service
public class NoteService {

    private final NoteRepository repository;

    // Constructor injection: bagimliligi Spring verir
    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public List<Note> findAll() {
        return repository.findAllByOrderByIdDesc();
    }

    public Note create(Note request) {
        // id ve tarih istemciden alinmaz, sunucuda uretilir
        return repository.save(new Note(request.getTitle().trim(), request.getContent()));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Not bulunamadi: " + id);
        }
        repository.deleteById(id);
    }
}