package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {
	Optional<Doctor> findByUser_Id(Long userId);
}
