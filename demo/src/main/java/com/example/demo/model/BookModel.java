package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
//@SuperBuilder
public class BookModel {

  private long id; 

  private String title;
  private String author;
  private int yearPublished;
}
