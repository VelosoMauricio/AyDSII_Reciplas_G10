package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.exceptions.books.BookAlreadyExistsException;
import com.example.demo.exceptions.books.BookNotFoundException;
import com.example.demo.model.BookModel;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {
  private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookModel> getAllBooks() {
        return bookRepository.findAll();
    }

    public BookModel getBookById(Long id) {
        return bookRepository
          .findById(id)
          .orElseThrow(() -> new BookNotFoundException(id));
    }

    public BookModel createBook(BookModel book) {
      if (bookRepository.findById(book.getId()).isPresent()){
        throw new BookAlreadyExistsException(book.getId());
      }
    
      bookRepository.createBook(book);

      return book;
    }

    public void deleteBookById(Long id) {

      bookRepository.findById(id)
      .orElseThrow(() -> new BookNotFoundException(id));

      bookRepository.deleteBookById(id);
    }
}
