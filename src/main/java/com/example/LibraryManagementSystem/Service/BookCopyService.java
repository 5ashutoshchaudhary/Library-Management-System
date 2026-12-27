package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.BookCopyRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.BookCopyResponseDTO;
import com.example.LibraryManagementSystem.Entity.Book;
import com.example.LibraryManagementSystem.Entity.BookCopy;
import com.example.LibraryManagementSystem.Entity.Rack;
import com.example.LibraryManagementSystem.Enums.BookCopyStatus;
import com.example.LibraryManagementSystem.Exception.BookCopyNotFoundException;
import com.example.LibraryManagementSystem.Exception.RackNotFoundException;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.Repository.BookCopyRepository;
import com.example.LibraryManagementSystem.Repository.BookRepository;
import com.example.LibraryManagementSystem.Repository.RackRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookCopyService {

    private final BookCopyRepository bookCopyRepository;
    private final BookRepository bookRepository;
    private final RackRepository rackRepository;

    @Transactional
    public BookCopyResponseDTO createBookCopy(BookCopyRequestDTO req) {

        Book book = bookRepository.findById(req.getBookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found with id: " + req.getBookId()
                        )
                );

        Rack rack = rackRepository.findById(req.getRackId())
                .orElseThrow(() ->
                        new RackNotFoundException(
                                "Rack not found with id: " + req.getRackId()
                        )
                );

        BookCopy bookCopy = new BookCopy();

        bookCopy.setBarcode(req.getBarcode());
        bookCopy.setBook(book);
        bookCopy.setRack(rack);
        bookCopy.setStatus(req.getStatus());

        BookCopy savedBookCopy = bookCopyRepository.save(bookCopy);

        return mapToResponseDTO(savedBookCopy);
    }

    @Transactional(readOnly = true)
    public List<BookCopyResponseDTO> findAllBookCopies() {

        return bookCopyRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }


    @Transactional(readOnly = true)
    public BookCopyResponseDTO getBookCopyById(Long id) {

        BookCopy bookCopy = bookCopyRepository.findById(id)
                .orElseThrow(() ->
                        new BookCopyNotFoundException(
                                "Book copy not found with id: " + id
                        )
                );

        return mapToResponseDTO(bookCopy);
    }


    @Transactional
    public BookCopyResponseDTO updateBookCopy(
            Long id,
            BookCopyRequestDTO req) {

        BookCopy existingBookCopy = bookCopyRepository.findById(id)
                .orElseThrow(() ->
                        new BookCopyNotFoundException(
                                "Book copy not found with id: " + id
                        )
                );

        Book book = bookRepository.findById(req.getBookId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Book not found with id: " + req.getBookId()
                        )
                );

        Rack rack = rackRepository.findById(req.getRackId())
                .orElseThrow(() ->
                        new RackNotFoundException(
                                "Rack not found with id: " + req.getRackId()
                        )
                );

        existingBookCopy.setBarcode(req.getBarcode());
        existingBookCopy.setBook(book);
        existingBookCopy.setRack(rack);

        BookCopy updatedBookCopy =
                bookCopyRepository.save(existingBookCopy);

        return mapToResponseDTO(updatedBookCopy);
    }

    @Transactional
    public String deleteBookCopy(Long id) {

        BookCopy bookCopy = bookCopyRepository.findById(id)
                .orElseThrow(() ->
                        new BookCopyNotFoundException(
                                "Book copy not found with id: " + id
                        )
                );

        if (bookCopy.getStatus() == BookCopyStatus.BORROWED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Borrowed book copy cannot be deleted"
            );
        }

        bookCopyRepository.delete(bookCopy);

        return "Book Copy Deleted Successfully";
    }


    private BookCopyResponseDTO mapToResponseDTO(BookCopy bookCopy) {

        BookCopyResponseDTO res = new BookCopyResponseDTO();

        res.setBarcode(bookCopy.getBarcode());
        res.setStatus(bookCopy.getStatus());

        res.setBookId(bookCopy.getBook().getId());
        res.setBookTitle(bookCopy.getBook().getTitle());

        Rack rack = bookCopy.getRack();

        res.setRackId(rack.getId());
        res.setFloorNumber(rack.getFloorNumber());
        res.setRoomNumber(rack.getRoomNumber());
        res.setAisleNumber(rack.getAisleNumber());
        res.setRackNumber(rack.getRackNumber());
        res.setShelfNumber(rack.getShelfNumber());
        res.setPositionNumber(rack.getPositionNumber());

        return res;
    }
}
