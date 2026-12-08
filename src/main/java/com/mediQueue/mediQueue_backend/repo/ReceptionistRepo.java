package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Receptionist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReceptionistRepo extends JpaRepository<Receptionist, Long> {
    Optional<Receptionist> findByDoctor_Id(Long doctorId);
    Optional<Receptionist> findByUser_Id(Long userId);

    boolean existsByMedicalCenters_Id(Long medicalCenterId);
}

