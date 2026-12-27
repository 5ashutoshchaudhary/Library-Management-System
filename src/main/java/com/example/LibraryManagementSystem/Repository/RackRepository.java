package com.example.LibraryManagementSystem.Repository;

import com.example.LibraryManagementSystem.Entity.Rack;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RackRepository extends JpaRepository<Rack, Long> {

    boolean existsByFloorNumberAndRoomNumberAndAisleNumberAndRackNumberAndShelfNumberAndPositionNumber(
            String floorNumber,
            String roomNumber,
            String aisleNumber,
            String rackNumber,
            String shelfNumber,
            String positionNumber
    );

    boolean existsByFloorNumberAndRoomNumberAndAisleNumberAndRackNumberAndShelfNumberAndPositionNumberAndIdNot(
            String floorNumber,
            String roomNumber,
            String aisleNumber,
            String rackNumber,
            String shelfNumber,
            String positionNumber,
            Long id
    );
}
