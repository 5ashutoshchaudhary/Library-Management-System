package com.example.LibraryManagementSystem.Dto.Response;

import com.example.LibraryManagementSystem.Enums.LoanStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LoanResponseDTO {
    private Long id;

    private Long studentId;
    private String studentName;

    private Long bookCopyId;
    private String barcode;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private LoanStatus status;
}
