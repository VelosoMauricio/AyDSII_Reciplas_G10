package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StatisticsModel {
  private double average;
  private double min;
  private double max;
  private int quantity;
}
