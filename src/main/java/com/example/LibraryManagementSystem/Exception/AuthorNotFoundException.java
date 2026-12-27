package com.example.LibraryManagementSystem.Exception;

public class AuthorNotFoundException extends ResourceNotFoundException{
    public AuthorNotFoundException(String message) {
        super(message);
    }
}
