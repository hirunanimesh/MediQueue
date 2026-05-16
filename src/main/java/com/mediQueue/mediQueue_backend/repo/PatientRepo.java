package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepo extends JpaRepository<Patient,Long> {

}
