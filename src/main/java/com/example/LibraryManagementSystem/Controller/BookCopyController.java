package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Dto.Request.BookCopyRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.BookCopyResponseDTO;
import com.example.LibraryManagementSystem.Service.BookCopyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookcopies")
@RequiredArgsConstructor
public class BookCopyController {

    private final BookCopyService bookCopyService;

    @GetMapping
    public ResponseEntity<List<BookCopyResponseDTO>> getAllBookCopies() {
        return ResponseEntity.ok(bookCopyService.findAllBookCopies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookCopyResponseDTO> getBookCopy(@Valid @PathVariable Long id) {
        BookCopyResponseDTO bk = bookCopyService.getBookCopyById(id);
        return ResponseEntity.ok(bk);
    }

    @PostMapping
    public ResponseEntity<BookCopyResponseDTO> saveBookCopy(@Valid @RequestBody BookCopyRequestDTO bookCopyRequestDTO) {
        BookCopyResponseDTO bk = bookCopyService.createBookCopy(bookCopyRequestDTO);
        return new ResponseEntity<>(bk, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCopyResponseDTO> update(@PathVariable Long id, @Valid @RequestBody BookCopyRequestDTO bookCopyRequestDTO) {
        BookCopyResponseDTO bk = bookCopyService.updateBookCopy(id, bookCopyRequestDTO);
        return new ResponseEntity<>(bk, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookCopy(@PathVariable Long id) {
        bookCopyService.deleteBookCopy(id);
        return ResponseEntity.noContent().build();
    }


}
