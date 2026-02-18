package com.ug.techbridge_assessment.controller;

import com.ug.techbridge_assessment.dto.StaffRequestDTO;
import com.ug.techbridge_assessment.dto.StaffResponseDTO;
import com.ug.techbridge_assessment.service.StaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    /**
     * Fetch all registered ICT personnel records.
     * GET /api/staff
     */
    @GetMapping
    public ResponseEntity<List<StaffResponseDTO>> getAllStaff() {
        List<StaffResponseDTO> staffList = staffService.getAllStaff();
        return ResponseEntity.ok(staffList);
    }

    /**
     * Retrieve detailed record for a specific staff member.
     * GET /api/staff/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<StaffResponseDTO> getStaffById(@PathVariable UUID id) {
        StaffResponseDTO staff = staffService.getStaffById(id);
        return ResponseEntity.ok(staff);
    }

    /**
     * Register a new ICT staff member.
     * POST /api/staff
     */
    @PostMapping
    public ResponseEntity<StaffResponseDTO> createStaff(@Valid @RequestBody StaffRequestDTO requestDTO) {
        StaffResponseDTO createdStaff = staffService.createStaff(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStaff);
    }
}
