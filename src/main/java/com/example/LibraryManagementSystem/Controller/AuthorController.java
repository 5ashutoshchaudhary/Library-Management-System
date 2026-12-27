package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Dto.Request.AuthorRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.AuthorResponseDTO;
import com.example.LibraryManagementSystem.Service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponseDTO> createAuthor(@Valid @RequestBody AuthorRequestDTO authorRequestDTO) {

        AuthorResponseDTO response = authorService.saveAuthor(authorRequestDTO);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponseDTO>> getAllAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> getAuthorById(@Valid @PathVariable long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

}
