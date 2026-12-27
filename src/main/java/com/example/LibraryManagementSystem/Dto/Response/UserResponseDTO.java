package com.example.LibraryManagementSystem.Dto.Response;

import com.example.LibraryManagementSystem.Enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {

    private Long id;

    private String username;

    private String email;

    private UserRole role;

    private boolean active;
}
