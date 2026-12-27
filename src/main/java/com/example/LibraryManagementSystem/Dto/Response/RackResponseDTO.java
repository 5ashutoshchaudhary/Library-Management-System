package com.example.LibraryManagementSystem.Dto.Response;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RackResponseDTO {

    private Long id;

    private String floorNumber;
    private String roomNumber;
    private String aisleNumber;
    private String rackNumber;
    private String shelfNumber;
    private String positionNumber;

    private Set<BookCopyResponseDTO> bookCopies;
}