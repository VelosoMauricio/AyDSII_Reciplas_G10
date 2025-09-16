/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.demo.controller;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.HourModel;
import com.example.demo.services.HourService;

@RestController
@RequestMapping(("/hora"))
public class HourController {
  private final HourService hourService;

  public HourController(HourService hourService){
    this.hourService = hourService;
  }


  @GetMapping
  public HourModel getHour(
    @RequestParam(required=true, name="fecha") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date,
    @RequestParam(required=true, name="origen") ZoneId origin,
    @RequestParam(required=true, name="destino") ZoneId destine
  ){
    return hourService.getDateTime(date, origin, destine);
  }
}
