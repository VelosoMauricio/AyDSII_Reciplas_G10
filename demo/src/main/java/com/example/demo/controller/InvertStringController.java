/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.InvertStringModel;
import com.example.demo.services.InvertStringService;

/** 
 * @author lautaro
 */

@RestController
public class InvertStringController {

  private final InvertStringService invertStringService;
  
  public InvertStringController(InvertStringService invertStringService) {
    this.invertStringService = invertStringService;
  }

  @GetMapping("/invert/{input}")
  public InvertStringModel invertString(@PathVariable String input) {
    return invertStringService.invertString(input);
  }

}
