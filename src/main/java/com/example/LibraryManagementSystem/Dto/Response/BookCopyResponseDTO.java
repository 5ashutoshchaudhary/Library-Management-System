package com.example.LibraryManagementSystem.Dto.Response;

import com.example.LibraryManagementSystem.Enums.BookCopyStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookCopyResponseDTO {

    private Long id;
    private String barcode;
    private BookCopyStatus status;
    private Long bookId;
    private String bookTitle;
    private Long rackId;
    private String floorNumber;
    private String roomNumber;
    private String aisleNumber;
    private String rackNumber;
    private String shelfNumber;
    private String positionNumber;

}