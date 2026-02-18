package com.ug.techbridge_assessment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffResponseDTO {

    private UUID id;
    private String name;
    private String role;
    private String email;
    private LocalDateTime createdAt;
}
