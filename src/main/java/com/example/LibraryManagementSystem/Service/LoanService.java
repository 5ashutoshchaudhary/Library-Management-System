package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.LoanRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.LoanResponseDTO;
import com.example.LibraryManagementSystem.Entity.BookCopy;
import com.example.LibraryManagementSystem.Entity.Loan;
import com.example.LibraryManagementSystem.Entity.Student;
import com.example.LibraryManagementSystem.Enums.BookCopyStatus;
import com.example.LibraryManagementSystem.Enums.LoanStatus;
import com.example.LibraryManagementSystem.Exception.InvalidArgumentException;
import com.example.LibraryManagementSystem.Exception.ResourceAlreadyExistsException;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.Repository.BookCopyRepository;
import com.example.LibraryManagementSystem.Repository.LoanRepository;
import com.example.LibraryManagementSystem.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;
    private final StudentRepository studentRepository;
    private final BookCopyRepository bookCopyRepository;

    @Transactional
    public LoanResponseDTO createLoan(LoanRequestDTO req) {

        Student student = studentRepository
                .findById(req.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + req.getStudentId()
                ));

        BookCopy bookCopy = bookCopyRepository
                .findById(req.getBookCopyId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Book copy not found with id: " + req.getBookCopyId()
                ));

        if (bookCopy.getStatus() != BookCopyStatus.AVAILABLE) {
            throw new ResourceNotFoundException(
                    "Book copy is not available"
            );
        }

        if (loanRepository.existsByBookCopyIdAndReturnDateIsNull(
                req.getBookCopyId())) {

            throw new ResourceAlreadyExistsException(
                    "Book copy is already issued"
            );
        }

        if (req.getDueDate() == null ||
                !req.getDueDate().isAfter(LocalDate.now())) {

            throw new InvalidArgumentException(
                    "Due date must be in the future"
            );
        }

        Loan loan = new Loan();

        loan.setStudent(student);
        loan.setBookCopy(bookCopy);
        loan.setIssueDate(LocalDate.now());
        loan.setDueDate(req.getDueDate());
        loan.setStatus(LoanStatus.BORROWED);

        bookCopy.setStatus(BookCopyStatus.BORROWED);

        Loan savedLoan = loanRepository.save(loan);

        return mapToResponse(savedLoan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getAllLoans() {

        return loanRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public LoanResponseDTO getLoanById(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Loan not found with id: " + id
                ));

        return mapToResponse(loan);
    }

    @Transactional
    public LoanResponseDTO returnBook(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Loan not found with id: " + id
                ));

        if (loan.getReturnDate() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Book is already returned"
            );
        }

        loan.setReturnDate(LocalDate.now());
        loan.setStatus(LoanStatus.RETURNED);
        BookCopy bookCopy = loan.getBookCopy();
        bookCopy.setStatus(BookCopyStatus.AVAILABLE);
        bookCopyRepository.save(bookCopy);
        Loan updatedLoan = loanRepository.save(loan);

        return mapToResponse(updatedLoan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getLoansByStudentId(Long studentId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException(
                    "Student not found with id: " + studentId
            );
        }

        return loanRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private LoanResponseDTO mapToResponse(Loan loan) {

        LoanResponseDTO response = new LoanResponseDTO();

        response.setId(loan.getId());
        response.setIssueDate(loan.getIssueDate());
        response.setDueDate(loan.getDueDate());
        response.setReturnDate(loan.getReturnDate());
        response.setStatus(loan.getStatus());

        response.setStudentId(loan.getStudent().getId());
        response.setBookCopyId(loan.getBookCopy().getId());

        return response;
    }
}
