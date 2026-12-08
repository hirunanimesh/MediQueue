package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepo extends JpaRepository<Session,Long> {
    Boolean existsBySessionTemplateAndSessionDate(SessionTemplates sessionTemplate, LocalDate date);

    List<Session> findAllByMedicalCenter_Id(long medicalCenterId);

    @Query("""
            SELECT s
            FROM Session s
            WHERE s.medicalCenter.id = :medicalCenterId
              AND s.status = :status
              AND (s.sessionDate > :today OR (s.sessionDate = :today AND s.startTime >= :currentTime))
            ORDER BY s.sessionDate, s.startTime
            """)
    List<Session> findUpcomingByMedicalCenter(
            @Param("medicalCenterId") long medicalCenterId,
            @Param("status") SessionStatus status,
            @Param("today") LocalDate today,
            @Param("currentTime") LocalTime currentTime
    );

    @Query("""
            SELECT s
            FROM Session s
            JOIN s.medicalCenter medicalCenter
            WHERE s.status = :status
              AND (:medicalCenterId IS NULL OR medicalCenter.id = :medicalCenterId)
              AND medicalCenter.id IN (
                  SELECT assignedCenter.id
                  FROM Receptionist receptionist
                  JOIN receptionist.medicalCenters assignedCenter
                  WHERE receptionist.id = :receptionistId
              )
            ORDER BY s.sessionDate, s.startTime
            """)
    List<Session> findAssignedSessionsByStatus(
            @Param("receptionistId") Long receptionistId,
            @Param("status") SessionStatus status,
            @Param("medicalCenterId") Long medicalCenterId
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Session s WHERE s.id = :sessionId")
    Optional<Session> findByIdForUpdate(@Param("sessionId") Long sessionId);
}
