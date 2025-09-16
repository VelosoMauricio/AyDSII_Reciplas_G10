package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BookModel;
import com.example.demo.services.BookService;

@RestController
@RequestMapping(("/libros"))
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping
  public List<BookModel> getAllBooks() {
    return bookService.getAllBooks();
  }

  @GetMapping("/{id}")
  public BookModel getBookById(@PathVariable Long id) {
    return bookService.getBookById(id);
  }

  @PostMapping
  public ResponseEntity<BookModel> createBook(@RequestBody BookModel book) {
    BookModel bookCreated = bookService.createBook(book);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(bookCreated);
  }

  @DeleteMapping("/{id}")
  public void deleteBook(@PathVariable Long id) {
    bookService.deleteBookById(id);
  }

}
