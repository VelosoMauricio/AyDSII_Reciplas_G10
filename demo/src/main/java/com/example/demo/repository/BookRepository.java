package com.example.demo.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.model.BookModel;


@Repository
public class BookRepository {
  private final List<BookModel> books = new ArrayList<>();

  public BookRepository(){ }
  
  public List<BookModel> findAll(){
    return books;
  }

  public Optional<BookModel> findById(long id){
    return books.stream()
            .filter(b -> b.getId() == id)
            .findFirst();
  }

  public void createBook(BookModel book){
    books.add(book);
  }

  public void deleteBookById(Long id){
    books.removeIf(b -> b.getId() == id);
  }
}


