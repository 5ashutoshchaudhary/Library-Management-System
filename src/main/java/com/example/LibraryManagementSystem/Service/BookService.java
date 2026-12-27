package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.BookRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.BookResponseDTO;
import com.example.LibraryManagementSystem.Entity.Author;
import com.example.LibraryManagementSystem.Entity.Book;
import com.example.LibraryManagementSystem.Entity.BookCopy;
import com.example.LibraryManagementSystem.Entity.Category;
import com.example.LibraryManagementSystem.Exception.BookNotFoundException;
import com.example.LibraryManagementSystem.Exception.CategoryNotFoundException;
import com.example.LibraryManagementSystem.Repository.AuthorRepository;
import com.example.LibraryManagementSystem.Repository.BookRepository;
import com.example.LibraryManagementSystem.Repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookResponseDTO createBook(BookRequestDTO req) {

        if (bookRepository.existsByIsbn(req.getIsbn())) {
            throw new IllegalArgumentException("Book already exists");
        }

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found"));

        Set<Author> authors = authorRepository.findAllById(req.getAuthorIds())
                .stream()
                .collect(Collectors.toSet());

        if (authors.size() != req.getAuthorIds().size()) {
            throw new IllegalArgumentException("One or more authors do not exist");
        }

        Book book = new Book();

        book.setTitle(req.getTitle());
        book.setIsbn(req.getIsbn());
        book.setCategory(category);
        book.setAuthors(authors);
        book.setPublisher(req.getPublisher());
        book.setPublicationDate(req.getPublicationDate());
        book.setDescription(req.getDescription());

        Book savedBook = bookRepository.save(book);

        return toResponseDTO(savedBook);
    }

    public BookResponseDTO updateBook(Long id, BookRequestDTO req) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + id));

        if (!book.getIsbn().equals(req.getIsbn())
                && bookRepository.existsByIsbn(req.getIsbn())) {

            throw new IllegalArgumentException("ISBN already exists");
        }

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id: " + req.getCategoryId()));

        Set<Author> authors = authorRepository.findAllById(req.getAuthorIds())
                .stream()
                .collect(Collectors.toSet());

        if (authors.size() != req.getAuthorIds().size()) {
            throw new IllegalArgumentException("One or more authors do not exist");
        }

        book.setTitle(req.getTitle());
        book.setIsbn(req.getIsbn());
        book.setPublisher(req.getPublisher());
        book.setPublicationDate(req.getPublicationDate());
        book.setDescription(req.getDescription());

        book.setCategory(category);
        book.setAuthors(authors);

        Book updatedBook = bookRepository.save(book);

        return toResponseDTO(updatedBook);
    }

    @Transactional(readOnly = true)
    public BookResponseDTO getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + id));

        return toResponseDTO(book);
    }

    @Transactional(readOnly = true)
    public List<BookResponseDTO> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public String deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with id: " + id));

        bookRepository.delete(book);

        return "Deleted Book with id: " + id;
    }

    private BookResponseDTO toResponseDTO(Book book) {

        BookResponseDTO responseDTO = new BookResponseDTO();

        responseDTO.setId(book.getId());
        responseDTO.setTitle(book.getTitle());
        responseDTO.setIsbn(book.getIsbn());
        responseDTO.setPublisher(book.getPublisher());
        responseDTO.setPublishedDate(book.getPublicationDate());
        responseDTO.setDescription(book.getDescription());

        responseDTO.setAuthors(
                book.getAuthors()
                        .stream()
                        .map(Author::getName)
                        .collect(Collectors.toSet())
        );

        responseDTO.setCategory(book.getCategory().getName());

        responseDTO.setBookCopyIds(
                book.getBookCopies()
                        .stream()
                        .map(BookCopy::getId)
                        .collect(Collectors.toSet())
        );

        return responseDTO;
    }
}
