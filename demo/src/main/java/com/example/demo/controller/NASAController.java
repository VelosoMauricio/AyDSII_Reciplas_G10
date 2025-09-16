package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Nasa.NasaPhotosResponse;
import com.example.demo.dto.Nasa.Photo;
import com.example.demo.services.NASAService;

@RestController
@RequestMapping(("/nasa"))
public class NASAController {
  private final NASAService service;

    public NASAController(NASAService service) {
        this.service = service;
    }

    @GetMapping("/last")
    public ResponseEntity<NasaPhotosResponse> getPhotosToday(){
      return ResponseEntity
      .status(200)
      .body(service.getPhotosToday());
    }

    @GetMapping("/random")
    public ResponseEntity<Photo> getRandomPhoto(@RequestParam(required=true) String earth_date){      
      return ResponseEntity
      .status(200)
      .body(service.getRandomPhoto(earth_date));
    }
  
}
