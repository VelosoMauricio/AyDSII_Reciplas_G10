package com.example.demo.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.NoteDto;
import com.example.demo.model.NoteModel;
import com.example.demo.repository.NoteRepository;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<NoteModel> getAllNotes() {
        return noteRepository.findAll();
    }

    public NoteModel getNoteById(Long id) {
        return noteRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se ha encontrado ninguna nota con el id " + id));
    }

    public NoteModel createNote(NoteDto note) {
        return noteRepository.createNote(note);
    }

    public void deleteNoteById(Long id) {

        noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se ha encontrado ninguna nota con el id " + id));

        noteRepository.deleteNoteById(id);
    }
}
