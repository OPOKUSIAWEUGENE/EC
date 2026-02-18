package com.ug.techbridge_assessment.repository;

import com.ug.techbridge_assessment.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StaffRepository extends JpaRepository<Staff, UUID> {
    
    Optional<Staff> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
