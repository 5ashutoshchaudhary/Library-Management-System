package com.example.LibraryManagementSystem.Dto.Response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class StudentResponseDTO {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private LocalDate membershipDate;

    private List<LoanResponseDTO> loans;
}
