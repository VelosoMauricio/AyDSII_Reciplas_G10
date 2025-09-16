package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.MovieDto;
import com.example.demo.model.MovieModel;
import com.example.demo.services.MovieService;

@RestController
@RequestMapping("/peliculas")
public class MovieController {
  

  private final MovieService movieService;

  public MovieController(MovieService movieService){
    this.movieService = movieService;
  }


  @GetMapping
  public List<MovieModel> getAllMovies(){
    return movieService.getAllMovies();
  }
  

  @GetMapping("/buscar")
  public MovieModel getMovieByTitle(@RequestParam(required=true) String titulo){
    return movieService.getMovieByTitle(titulo);    
  }

  @PostMapping
  public MovieModel createMovie(@RequestBody MovieDto movie){
    return movieService.createMovie(movie);
  }

  @DeleteMapping("/{id}")
  public void deleteMovieById(@PathVariable Long id ){
    movieService.deleteMovieById(id);
  }

  
}
