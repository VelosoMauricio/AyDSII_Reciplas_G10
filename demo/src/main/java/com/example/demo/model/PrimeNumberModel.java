package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PrimeNumberModel {
  private final int number;
  private final boolean isPrime;
}
