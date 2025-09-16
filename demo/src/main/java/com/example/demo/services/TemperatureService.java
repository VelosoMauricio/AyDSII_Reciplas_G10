/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.interfaces.iTemperature;
import com.example.demo.model.TemperatureModel;

/**
 *
 * @author lautaro
 */
@Service
public class TemperatureService implements iTemperature {
  
  @Override
  public TemperatureModel convertToFahrenheit(double celsius) {
    double fahrenheit = (celsius * 9/5) + 32;
    return new TemperatureModel(celsius, fahrenheit);
  }

}
