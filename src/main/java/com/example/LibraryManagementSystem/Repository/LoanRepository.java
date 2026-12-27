package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.Entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    boolean existsByBookCopyIdAndReturnDateIsNull(Long bookCopyId);

    List<Loan> findByStudentId(Long studentId);

    boolean existsByStudentId(Long bookId);
}