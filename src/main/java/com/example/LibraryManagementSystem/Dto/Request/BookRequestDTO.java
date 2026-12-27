package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookRequestDTO {

    @NotBlank(message = "Book title is Required")
    @Size(min = 2, max = 150)
    private String title;

    @NotBlank(message = "ISBN is Required")
    private String isbn;

    @NotBlank(message = "Publisher is require")
    private String publisher;

    @PastOrPresent(message = "Publication data can not be in future")
    private LocalDate publicationDate;

    @Size(max = 2000, message = "description cannot exceed 2000 characters")
    private String description;

    @NotEmpty(message = "At least one author is required")
    private Set<Long> authorIds;

    @NotNull(message = "Category id is required")
    private Long categoryId;


}
