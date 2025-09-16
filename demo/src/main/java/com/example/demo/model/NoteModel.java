package com.example.demo.model;

import com.example.demo.dto.NoteDto;

import lombok.Data;

@Data
public class NoteModel{

  public NoteModel(long id, NoteDto note) {
      this.id = id;
      this.title = note.getTitle();
      this.author = note.getAuthor();
      this.yearPublished = note.getYearPublished();
  }

  private long id; 

  private String title;
  private String author;
  private int yearPublished;
}
