package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class AuthorRequestDTO {

    @NotBlank(message = "Name can not be empty")
    private String name;

    @Size(max = 10000, message = "biography should be written and cannot exceed 2000 characters")
    private String biography;

    @NotBlank(message = "Country is must")
    private String country;

    private Set<Long> bookIds;
}
