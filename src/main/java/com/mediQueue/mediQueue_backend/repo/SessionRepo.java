package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SessionRepo extends JpaRepository<Session,Long> {
    Boolean existsBySessionTemplateAndSessionDate(SessionTemplates sessionTemplate, LocalDate date);

    List<Session> findAllByMedicalCenter_Id(long medicalCenterId);
}
