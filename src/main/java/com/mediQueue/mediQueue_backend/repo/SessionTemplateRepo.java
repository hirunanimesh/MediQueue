package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.ENUM.DayOfWeek;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SessionTemplateRepo extends JpaRepository<SessionTemplates, Long> {
    List<SessionTemplates> findByActiveTrueAndDayOfWeek(DayOfWeek dayOfWeek);
}
