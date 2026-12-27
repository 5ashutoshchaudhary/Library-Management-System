package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LoanRequestDTO {
    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Book copy ID is required")
    private Long bookCopyId;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;
}
