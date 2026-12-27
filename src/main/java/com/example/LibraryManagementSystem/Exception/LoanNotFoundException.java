package com.example.LibraryManagementSystem.Exception;

public class LoanNotFoundException extends ResourceNotFoundException {
    public LoanNotFoundException(String message) {
        super(message);
    }
}
