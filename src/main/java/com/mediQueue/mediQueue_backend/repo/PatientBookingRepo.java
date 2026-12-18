package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.PatientBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientBookingRepo extends JpaRepository<PatientBooking, Long> {
    List<PatientBooking> findAllByPatient_IdOrderBySession_SessionDateAscSession_StartTimeAsc(Long patientId);

    boolean existsByPatient_IdAndSession_Id(Long patientId, Long sessionId);

    boolean existsBySession_IdAndNumber(Long sessionId, Integer number);

    long countBySession_Id(Long sessionId);

    @Query("SELECT COALESCE(MAX(booking.number), 0) FROM PatientBooking booking WHERE booking.session.id = :sessionId")
    Integer findMaximumNumberBySessionId(@Param("sessionId") Long sessionId);

    @Query("SELECT DISTINCT booking.patient.user.id FROM PatientBooking booking " +
            "WHERE booking.session.id = :sessionId")
    List<Long> findDistinctUserIdsBySessionId(@Param("sessionId") Long sessionId);
}
