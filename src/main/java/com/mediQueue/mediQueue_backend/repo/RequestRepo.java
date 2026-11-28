package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.Requests;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RequestRepo extends JpaRepository<Requests, Long> {

    /** Requests made by doctors for medical centers owned by the given doctor. */
    @Query("""
            SELECT request
            FROM Requests request
            JOIN request.medicalCenter medicalCenter
            WHERE medicalCenter.owner.id = :ownerDoctorId
            ORDER BY request.id DESC
            """)
    List<Requests> findIncomingRequestsForOwnedMedicalCenters(
            @Param("ownerDoctorId") Long ownerDoctorId
    );
}
