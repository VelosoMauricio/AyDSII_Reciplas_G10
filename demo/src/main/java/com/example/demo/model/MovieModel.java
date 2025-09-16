package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovieModel {
  private long id;
  private String title;
  private String director;
  private int year;
  private String genre;
}
