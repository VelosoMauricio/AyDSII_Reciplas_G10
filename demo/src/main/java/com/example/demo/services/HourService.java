package com.example.demo.services;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import com.example.demo.interfaces.iHour;
import com.example.demo.model.HourModel;

@Service
public class HourService implements iHour {
  
  public HourModel getDateTime(LocalDateTime date, ZoneId origin, ZoneId destine){
    
    ZonedDateTime argentina = date.atZone(origin);
    ZonedDateTime europeZonedDateTime = argentina.withZoneSameInstant(destine);
  
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    return new HourModel(
      argentina.format(fmt),
      europeZonedDateTime.format(fmt)
    );
  }
}
