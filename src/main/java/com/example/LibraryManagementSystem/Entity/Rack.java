package com.example.LibraryManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "racks",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_rack_location",
                        columnNames = {
                                "floor_number",
                                "room_number",
                                "aisle_number",
                                "rack_number",
                                "shelf_number",
                                "position_number"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "floor_number", nullable = false, length = 50)
    private String floorNumber;

    @Column(name = "room_number", nullable = false, length = 50)
    private String roomNumber;

    @Column(name = "aisle_number", nullable = false, length = 50)
    private String aisleNumber;

    @Column(name = "rack_number", nullable = false, length = 50)
    private String rackNumber;

    @Column(name = "shelf_number", nullable = false, length = 50)
    private String shelfNumber;

    @Column(name = "position_number", nullable = false, length = 50)
    private String positionNumber;
}
