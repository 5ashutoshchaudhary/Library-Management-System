package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.Entity.BookCopy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookCopyRepository extends JpaRepository<BookCopy,Long> {
    boolean existsByRack_Id(Long id);
}
