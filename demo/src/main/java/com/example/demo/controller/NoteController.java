package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.NoteDto;
import com.example.demo.model.NoteModel;
import com.example.demo.services.NoteService;

@RestController
@RequestMapping(("/notas"))
public class NoteController{

  private final NoteService noteService;

  public NoteController(NoteService noteService) {
    this.noteService = noteService;
  }

  @GetMapping
  public List<NoteModel> getAllNotes() {
    return noteService.getAllNotes();
  }

  @GetMapping("/{id}")
  public NoteModel getBookById(@PathVariable Long id) {
    return noteService.getNoteById(id);
  }

  @PostMapping
  public ResponseEntity<NoteModel> createBook(@RequestBody NoteDto note) {
    NoteModel noteCreated = noteService.createNote(note);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(noteCreated);
  }

  @DeleteMapping("/{id}")
  public void deleteNote(@PathVariable Long id) {
    noteService.deleteNoteById(id);
  }
}