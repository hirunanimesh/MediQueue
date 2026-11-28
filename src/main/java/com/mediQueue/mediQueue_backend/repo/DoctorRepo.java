package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {
	Optional<Doctor> findByUser_Id(Long userId);

	@Query("""
		SELECT mc
		FROM MedicalCenter mc
		WHERE (mc.owner IS NULL OR mc.owner.id <> :doctorId)
		  AND NOT EXISTS (
			  SELECT d
			  FROM Doctor d
			  JOIN d.assignedMedicalCenters assigned
			  WHERE d.id = :doctorId
			    AND assigned.id = mc.id
		  )
		""")
    List<MedicalCenter> findAvailableMedicalCenters(
			@Param("doctorId") Long doctorId
	);
}
