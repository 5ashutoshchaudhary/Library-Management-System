package com.example.LibraryManagementSystem.Controller;

import com.example.LibraryManagementSystem.Dto.Request.RackRequestDTO;
import com.example.LibraryManagementSystem.Dto.Response.RackResponseDTO;
import com.example.LibraryManagementSystem.Service.RackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/racks")
@RequiredArgsConstructor
public class RackController {

    private final RackService rackService;

    @PostMapping
    public ResponseEntity<RackResponseDTO> createRack(
            @Valid @RequestBody RackRequestDTO req) {

        RackResponseDTO rack = rackService.createRack(req);

        return new ResponseEntity<>(rack, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RackResponseDTO>> getAllRacks() {

        List<RackResponseDTO> racks = rackService.getAllRacks();

        return ResponseEntity.ok(racks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RackResponseDTO> getRackById(
            @PathVariable Long id) {

        RackResponseDTO rack = rackService.getRackById(id);

        return ResponseEntity.ok(rack);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RackResponseDTO> updateRack(
            @PathVariable Long id,
            @Valid @RequestBody RackRequestDTO req) {

        RackResponseDTO rack = rackService.updateRack(id, req);

        return ResponseEntity.ok(rack);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRack(
            @PathVariable Long id) {

        rackService.deleteRack(id);

        return ResponseEntity.noContent().build();
    }
}
