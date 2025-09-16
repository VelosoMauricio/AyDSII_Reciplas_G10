package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.MovieDto;
import com.example.demo.model.MovieModel;
import com.example.demo.repository.MovieRepository;

@Service
public class MovieService {
  
  private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
      this.movieRepository = movieRepository;
    }


  public List<MovieModel> getAllMovies(){
    return movieRepository.findAll();
  }

  public MovieModel getMovieByTitle(String title){
    
    Optional<MovieModel> movieFounded = movieRepository.findByTitle(title);

    if(movieFounded == null){
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe ninguna película llamada " + title);
    }
    
    return movieFounded.get();
  }

  public MovieModel createMovie(MovieDto movie){
    return movieRepository.createMovie(movie);
  }


  public void deleteMovieById(long id){
    if(!movieRepository.existsById(id)){
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe ninguna película con id " + id);
    }

    movieRepository.removeById(id);
  }
}
