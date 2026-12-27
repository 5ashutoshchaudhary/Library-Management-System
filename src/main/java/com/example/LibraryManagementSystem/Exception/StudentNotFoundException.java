package com.example.LibraryManagementSystem.Exception;

public class StudentNotFoundException extends ResourceNotFoundException {
    public StudentNotFoundException(String message){
        super(message);
    }
}
