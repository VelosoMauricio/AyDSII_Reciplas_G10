/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.TemperatureModel;
import com.example.demo.services.TemperatureService;

/**
 *
 * @author lautaro
 */

@RestController
public class TemperatureController {

  private final TemperatureService temperatureService;

  public TemperatureController(TemperatureService temperatureService) {
    this.temperatureService = temperatureService;
  }

  @GetMapping("/farenheit/{celsius}")
  public TemperatureModel getFarenheit(@PathVariable double celsius){
    return temperatureService.convertToFahrenheit(celsius);
  }
}
