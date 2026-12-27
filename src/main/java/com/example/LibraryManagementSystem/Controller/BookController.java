package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Dto.Request.BookRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.BookResponseDTO;
import com.example.LibraryManagementSystem.Service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponseDTO> addBook(
            @Valid @RequestBody BookRequestDTO bookRequestDTO) {

        BookResponseDTO bookResponseDTO =
                bookService.createBook(bookRequestDTO);

        return new ResponseEntity<>(bookResponseDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> getAllBooks() {

        List<BookResponseDTO> bookResponseDTOs =
                bookService.getAllBooks();

        return new ResponseEntity<>(bookResponseDTOs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> getBookById(
            @PathVariable Long id) {

        BookResponseDTO bookResponseDTO =
                bookService.getBookById(id);

        return new ResponseEntity<>(bookResponseDTO, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(
            @Valid @RequestBody BookRequestDTO bookRequestDTO,
            @PathVariable Long id) {

        BookResponseDTO bookResponseDTO =
                bookService.updateBook(id, bookRequestDTO);

        return new ResponseEntity<>(bookResponseDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(
            @PathVariable Long id) {

        return ResponseEntity.ok(bookService.deleteBook(id));
    }
}