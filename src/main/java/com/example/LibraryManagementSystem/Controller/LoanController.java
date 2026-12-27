package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Dto.Request.LoanRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.LoanResponseDTO;
import com.example.LibraryManagementSystem.Service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public ResponseEntity<LoanResponseDTO> createLoan(
            @Valid @RequestBody LoanRequestDTO request) {

        LoanResponseDTO loan = loanService.createLoan(request);

        return new ResponseEntity<>(loan, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {

        List<LoanResponseDTO> loans = loanService.getAllLoans();

        return ResponseEntity.ok(loans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDTO> getLoanById(
            @PathVariable Long id) {

        LoanResponseDTO loan = loanService.getLoanById(id);

        return ResponseEntity.ok(loan);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<LoanResponseDTO> returnBook(
            @PathVariable Long id) {

        LoanResponseDTO loan = loanService.returnBook(id);

        return ResponseEntity.ok(loan);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<LoanResponseDTO>> getLoansByStudentId(
            @PathVariable Long studentId) {

        List<LoanResponseDTO> loans =
                loanService.getLoansByStudentId(studentId);

        return ResponseEntity.ok(loans);
    }
}
