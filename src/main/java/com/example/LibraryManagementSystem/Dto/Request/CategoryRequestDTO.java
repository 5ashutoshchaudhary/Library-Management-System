package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequestDTO {

    @NotBlank(message = "Category name is required")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
}
