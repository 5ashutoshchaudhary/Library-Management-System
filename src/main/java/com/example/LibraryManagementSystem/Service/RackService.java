package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Dto.Request.RackRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.RackResponseDTO;
import com.example.LibraryManagementSystem.Entity.Rack;
import com.example.LibraryManagementSystem.Exception.ResourceAlreadyExistsException;
import com.example.LibraryManagementSystem.Exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.Repository.BookCopyRepository;
import com.example.LibraryManagementSystem.Repository.RackRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RackService {

    private final RackRepository rackRepository;
    private final BookCopyRepository bookCopyRepository;

    // Create Rack
    @Transactional
    public RackResponseDTO createRack(RackRequestDTO req) {

        if (rackRepository
                .existsByFloorNumberAndRoomNumberAndAisleNumberAndRackNumberAndShelfNumberAndPositionNumber(
                        req.getFloorNumber(),
                        req.getRoomNumber(),
                        req.getAisleNumber(),
                        req.getRackNumber(),
                        req.getShelfNumber(),
                        req.getPositionNumber())) {

            throw new ResourceAlreadyExistsException(
                    "Rack location already exists"
            );
        }

        Rack rack = new Rack();

        rack.setFloorNumber(req.getFloorNumber());
        rack.setRoomNumber(req.getRoomNumber());
        rack.setAisleNumber(req.getAisleNumber());
        rack.setRackNumber(req.getRackNumber());
        rack.setShelfNumber(req.getShelfNumber());
        rack.setPositionNumber(req.getPositionNumber());

        Rack savedRack = rackRepository.save(rack);

        return mapToResponse(savedRack);
    }

    @Transactional(readOnly = true)
    public List<RackResponseDTO> getAllRacks() {

        return rackRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public RackResponseDTO getRackById(Long id) {

        Rack rack = findRackById(id);

        return mapToResponse(rack);
    }

    @Transactional
    public RackResponseDTO updateRack(
            Long id,
            RackRequestDTO req) {

        Rack rack = findRackById(id);

        if (rackRepository
                .existsByFloorNumberAndRoomNumberAndAisleNumberAndRackNumberAndShelfNumberAndPositionNumberAndIdNot(
                        req.getFloorNumber(),
                        req.getRoomNumber(),
                        req.getAisleNumber(),
                        req.getRackNumber(),
                        req.getShelfNumber(),
                        req.getPositionNumber(),
                        id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Rack location already exists"
            );
        }

        rack.setFloorNumber(req.getFloorNumber());
        rack.setRoomNumber(req.getRoomNumber());
        rack.setAisleNumber(req.getAisleNumber());
        rack.setRackNumber(req.getRackNumber());
        rack.setShelfNumber(req.getShelfNumber());
        rack.setPositionNumber(req.getPositionNumber());

        Rack updatedRack = rackRepository.save(rack);

        return mapToResponse(updatedRack);
    }

    // Delete Rack
    @Transactional
    public void deleteRack(Long id) {

        Rack rack = findRackById(id);

        if (bookCopyRepository.existsByRack_Id(id)) {

            throw new ResourceAlreadyExistsException(
                    "Cannot delete rack because book copies are present"
            );
        }

        rackRepository.delete(rack);
    }

    // Common method to find Rack
    private Rack findRackById(Long id) {

        return rackRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rack not found with id: " + id
                        ));
    }

    // Entity to Response DTO
    private RackResponseDTO mapToResponse(Rack rack) {

        RackResponseDTO response = new RackResponseDTO();

        response.setId(rack.getId());
        response.setFloorNumber(rack.getFloorNumber());
        response.setRoomNumber(rack.getRoomNumber());
        response.setAisleNumber(rack.getAisleNumber());
        response.setRackNumber(rack.getRackNumber());
        response.setShelfNumber(rack.getShelfNumber());
        response.setPositionNumber(rack.getPositionNumber());

        return response;
    }
}
