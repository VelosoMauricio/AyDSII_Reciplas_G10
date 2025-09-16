package com.example.demo.exceptions.books;

public class BookAlreadyExistsException extends RuntimeException {
    public BookAlreadyExistsException(Long id) {
        super("El libro con id " + id + " ya existe");
    }
}
