package com.example.LibraryManagementSystem.Dto.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDTO {

    private Long id;
    private String title;
    private String isbn;
    private String publisher;
    private LocalDate publishedDate;
    private String description;
    private Set<String> authors;
    private String category;
    private Set<Long> bookCopyIds;

    public BookResponseDTO(Long id, String title){
        this.id = id;
        this.title = title;
    }

}
