package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.dto.MovieDto;
import com.example.demo.model.MovieModel;

@Repository
public class MovieRepository {

  private List<MovieModel> movies;
  private long nextID = 1;


  public List<MovieModel> findAll(){
    return movies;
  }

  public Optional<MovieModel> findByTitle(String title){
    return movies
        .stream()
        .filter((m) -> m.getTitle().equals(title))
        .findFirst();
  }

  public MovieModel createMovie(MovieDto movieDto){

    MovieModel movie = new MovieModel(nextID, movieDto.getTitle(), movieDto.getDirector(), movieDto.getYear(), movieDto.getGenre());
    nextID++;
    
    movies.add(movie);
    
    return movie; 
  }

  public void removeById(long id){
    movies.removeIf(m -> m.getId() == id);
  }

  public boolean existsById(Long id){
    return movies
        .stream()
        .filter((m) -> m.getId() == id)
        .findFirst()
        .isPresent();
  }
}
