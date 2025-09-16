package com.example.demo.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Service;

import com.example.demo.dto.Nasa.NasaPhotosResponse;
import com.example.demo.dto.Nasa.Photo;
import com.example.demo.repository.NASARepository;

@Service
public class NASAService {
  private final NASARepository repository;

    public NASAService(NASARepository repository) {
        this.repository = repository;
    }

    public NasaPhotosResponse getPhotosToday(){

      try{
        return repository.fetchLatest();
      }
      catch(Exception e){
        throw new RuntimeException("Error al conectar con la API");
      }
    }

    public Photo getRandomPhoto(String date){

      final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-M-d");

      try {
        LocalDate dateFormated = LocalDate.parse(date, FORMAT);
        
        return repository.fetchRandom(date);
      }
      catch (DateTimeParseException e) {
        throw new IllegalArgumentException("Fecha inválida");
      }
      catch(Exception e){
        throw new RuntimeException("Error al conectar con la API");
      }
  
    }
  
  
}
