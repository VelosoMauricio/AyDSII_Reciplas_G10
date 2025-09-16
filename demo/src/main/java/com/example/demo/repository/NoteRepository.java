package com.example.demo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.dto.NoteDto;
import com.example.demo.model.NoteModel;

@Repository
public class NoteRepository {
  private final List<NoteModel> notes = new ArrayList<>();
  private long nextId = 1;

  public NoteRepository(){ }
  
  public List<NoteModel> findAll(){
    return notes;
  }

  public Optional<NoteModel> findById(long id){
    return notes.stream()
            .filter(b -> b.getId() == id)
            .findFirst();
  }

  public NoteModel createNote(NoteDto note){
    
    NoteModel noteCreated = new NoteModel(nextId, note);
    
    nextId++;
    notes.add(noteCreated);

    return noteCreated;
  }

  public void deleteNoteById(Long id){
    notes.removeIf(b -> b.getId() == id);
  }
}
