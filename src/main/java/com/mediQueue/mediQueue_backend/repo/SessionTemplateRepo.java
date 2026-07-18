package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionTemplateRepo extends JpaRepository<SessionTemplates, Long> {
}
