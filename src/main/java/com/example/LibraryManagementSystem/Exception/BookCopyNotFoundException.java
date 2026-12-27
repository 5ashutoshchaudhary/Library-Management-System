package com.example.LibraryManagementSystem.Exception;

public class BookCopyNotFoundException extends ResourceNotFoundException{
    public BookCopyNotFoundException(String message) {
        super(message);
    }
}
