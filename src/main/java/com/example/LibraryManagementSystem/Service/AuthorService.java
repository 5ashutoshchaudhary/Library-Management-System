package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.AuthorRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.AuthorResponseDTO;
import com.example.LibraryManagementSystem.Dto.Response.BookResponseDTO;
import com.example.LibraryManagementSystem.Entity.Author;
import com.example.LibraryManagementSystem.Entity.Book;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.Repository.AuthorRepository;
import com.example.LibraryManagementSystem.Repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorService(
            AuthorRepository authorRepository,
            BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public AuthorResponseDTO saveAuthor(AuthorRequestDTO req) {
        Author author = new Author();

        author.setName(req.getName());
        author.setBiography(req.getBiography());
        author.setCountry(req.getCountry());

        author = authorRepository.save(author);

        if (req.getBookIds() != null && !req.getBookIds().isEmpty()) {
            Set<Long> requestedIds = new HashSet<>(req.getBookIds());
            List<Book> books = bookRepository.findAllById(requestedIds);

            if (books.size() != requestedIds.size()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "One or more book IDs were not found"
                );
            }

            for (Book book : books) {
                author.getBooks().add(book);
                book.getAuthors().add(author);
            }

            bookRepository.saveAll(books);
        }

        return toResponseDTO(author);
    }

    private AuthorResponseDTO toResponseDTO(Author author) {
        AuthorResponseDTO response = new AuthorResponseDTO();

        response.setId(author.getId());
        response.setName(author.getName());
        response.setBiography(author.getBiography());
        response.setCountry(author.getCountry());

        response.setBooks(
                author.getBooks().stream()
                        .map(book -> new BookResponseDTO(
                                book.getId(),
                                book.getTitle()
                        ))
                        .toList()
        );

        return response;
    }

    @Transactional
    public List<AuthorResponseDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Transactional
    public AuthorResponseDTO getAuthorById(Long id){
        return toResponseDTO(authorRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Could Not found the Author with id: " + id)
        ));
    }

}
