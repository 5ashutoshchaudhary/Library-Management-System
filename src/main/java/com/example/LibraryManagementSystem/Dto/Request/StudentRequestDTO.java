package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class StudentRequestDTO {

    @NotBlank(message = "Name is Required")
    @Size(min = 3, max = 50)
    private String name;

    @NotBlank(message = "Email is Required")
    @Email(message = "Enter a valid Email")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phone;
    
}