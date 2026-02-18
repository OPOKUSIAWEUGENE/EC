package com.ug.techbridge_assessment.service;

import com.ug.techbridge_assessment.dto.StaffRequestDTO;
import com.ug.techbridge_assessment.dto.StaffResponseDTO;
import com.ug.techbridge_assessment.model.Staff;
import com.ug.techbridge_assessment.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StaffService {

    private final StaffRepository staffRepository;

    @Transactional(readOnly = true)
    public List<StaffResponseDTO> getAllStaff() {
        return staffRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public StaffResponseDTO getStaffById(UUID id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found with id: " + id));
        return mapToDTO(staff);
    }

    @Transactional
    public StaffResponseDTO createStaff(StaffRequestDTO requestDTO) {
        if (staffRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already exists: " + requestDTO.getEmail());
        }

        Staff staff = mapToEntity(requestDTO);
        Staff savedStaff = staffRepository.save(staff);
        return mapToDTO(savedStaff);
    }

    private StaffResponseDTO mapToDTO(Staff staff) {
        return StaffResponseDTO.builder()
                .id(staff.getId())
                .name(staff.getName())
                .role(staff.getRole())
                .email(staff.getEmail())
                .createdAt(staff.getCreatedAt())
                .build();
    }

    private Staff mapToEntity(StaffRequestDTO dto) {
        return Staff.builder()
                .name(dto.getName())
                .role(dto.getRole())
                .email(dto.getEmail())
                .build();
    }
}
