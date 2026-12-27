package com.example.LibraryManagementSystem.Dto.Response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class AuthorResponseDTO {

    private Long id;
    private String name;
    private String biography;
    private String country;
    private List<BookResponseDTO> books;

}
