package com.example.LibraryManagementSystem.Dto.Request;

import com.example.LibraryManagementSystem.Enums.BookCopyStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookCopyRequestDTO {

    @NotBlank(message = "Barcode is required")
    private String barcode;

    @NotNull(message = "Book copy status is required")
    private BookCopyStatus status;

    @NotNull(message = "Book ID is required")
    private Long bookId;

    @NotNull(message = "Rack ID is required")
    private Long rackId;
}
