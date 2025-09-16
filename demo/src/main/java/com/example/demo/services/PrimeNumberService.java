package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.interfaces.iPrimeNumber;
import com.example.demo.model.PrimeNumberModel;

@Service
public class PrimeNumberService implements iPrimeNumber {

  @Override
  public PrimeNumberModel isPrime(int number) {

    if (number <= 1) {
      return new PrimeNumberModel(number, false);
    }

    boolean isPrime = true;

    for (int i = 2; i <= Math.sqrt(number); i++) {
      if (number % i == 0) {
        isPrime = false;
        break;
      }
    }

    return new PrimeNumberModel(number, isPrime);
  }
  
}
