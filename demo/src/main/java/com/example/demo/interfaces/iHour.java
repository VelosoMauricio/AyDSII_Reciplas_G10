package com.example.demo.interfaces;

import java.time.LocalDateTime;
import java.time.ZoneId;

import com.example.demo.model.HourModel;

public interface  iHour {
  public HourModel getDateTime(LocalDateTime date, ZoneId origin, ZoneId destine);
}
