package com.example.demo.exceptions.books;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("El libro con id " + id + " no existe");
    }
}