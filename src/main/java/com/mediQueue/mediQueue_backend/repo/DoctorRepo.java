package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepo extends JpaRepository<Doctor,Integer> {
}
