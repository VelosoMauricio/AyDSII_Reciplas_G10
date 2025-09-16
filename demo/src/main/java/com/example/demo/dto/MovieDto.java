package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovieDto {
  private String title;
  private String director;
  private int year;
  private String genre;
}
