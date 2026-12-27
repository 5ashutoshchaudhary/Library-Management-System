package com.example.LibraryManagementSystem.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RackRequestDTO {

    @NotBlank(message = "Floor number is required")
    private String floorNumber;

    @NotBlank(message = "Room number is required")
    private String roomNumber;

    @NotBlank(message = "Aisle number is required")
    private String aisleNumber;

    @NotBlank(message = "Rack number is required")
    private String rackNumber;

    @NotBlank(message = "Shelf number is required")
    private String shelfNumber;

    private String positionNumber;
}