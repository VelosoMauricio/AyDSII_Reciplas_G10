/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.PrimeNumberModel;
import com.example.demo.services.PrimeNumberService;

/**
 *
 * @author lautaro
 */

@RestController
public class PrimeNumberController {

  private final PrimeNumberService primeNumberService;

  public PrimeNumberController(PrimeNumberService primeNumberService) {
    this.primeNumberService = primeNumberService;
  }

  @GetMapping("/prime/{number}")
  public PrimeNumberModel isPrime(@PathVariable int number) {
    return primeNumberService.isPrime(number);
  }
  
}
