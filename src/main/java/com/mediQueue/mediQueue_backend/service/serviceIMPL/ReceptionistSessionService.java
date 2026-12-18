package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.dto.response.ReceptionistSessionDTO;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Receptionist;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.repo.ReceptionistRepo;
import com.mediQueue.mediQueue_backend.repo.SessionRepo;
import com.mediQueue.mediQueue_backend.event.SessionStartedEvent;
import jakarta.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReceptionistSessionService {
    private final ReceptionistRepo receptionistRepo;
    private final SessionRepo sessionRepo;
    private final ApplicationEventPublisher eventPublisher;

    public ReceptionistSessionService(
            ReceptionistRepo receptionistRepo,
            SessionRepo sessionRepo,
            ApplicationEventPublisher eventPublisher
    ) {
        this.receptionistRepo = receptionistRepo;
        this.sessionRepo = sessionRepo;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public List<ReceptionistSessionDTO> getUpcomingSessions(User currentUser, Long medicalCenterId) {
        Receptionist receptionist = getReceptionist(currentUser);
        return sessionRepo.findAssignedSessionsByStatus(
                        receptionist.getId(), SessionStatus.UPCOMING, medicalCenterId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional
    public ReceptionistSessionDTO getSession(User currentUser, Long sessionId) {
        Receptionist receptionist = getReceptionist(currentUser);
        Session session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> new BadRequest("Session not found"));
        ensureAssigned(receptionist, session);
        return toDTO(session);
    }

    @Transactional
    public ReceptionistSessionDTO startSession(User currentUser, Long sessionId) {
        Session session = getAssignedSessionForUpdate(currentUser, sessionId);
        if (session.getStatus() != SessionStatus.UPCOMING) {
            throw new BadRequest("Only upcoming sessions can be started");
        }
        session.setStatus(SessionStatus.RUNNING);
        session.setStartedAt(LocalDateTime.now());
        Session savedSession = sessionRepo.save(session);
        eventPublisher.publishEvent(new SessionStartedEvent(savedSession.getId()));
        return toDTO(savedSession);
    }

    @Transactional
    public ReceptionistSessionDTO nextPatient(User currentUser, Long sessionId) {
        Session session = getAssignedSessionForUpdate(currentUser, sessionId);
        if (session.getStatus() != SessionStatus.RUNNING) {
            throw new BadRequest("The session must be running to advance the queue");
        }

        int currentNumber = session.getCurrentNumber() == null ? 0 : session.getCurrentNumber();
        int maxPatients = session.getMaxPatients() == null ? 0 : session.getMaxPatients();
        if (currentNumber >= maxPatients) {
            throw new BadRequest("The session has reached its maximum patient count");
        }

        session.setCurrentNumber(currentNumber + 1);
        return toDTO(sessionRepo.save(session));
    }

    @Transactional
    public ReceptionistSessionDTO endSession(User currentUser, Long sessionId) {
        Session session = getAssignedSessionForUpdate(currentUser, sessionId);
        if (session.getStatus() != SessionStatus.RUNNING) {
            throw new BadRequest("Only running sessions can be ended");
        }
        session.setStatus(SessionStatus.COMPLETED);
        session.setEndedAt(LocalDateTime.now());
        return toDTO(sessionRepo.save(session));
    }

    private Receptionist getReceptionist(User currentUser) {
        return receptionistRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new BadRequest("Receptionist profile not found for the authenticated user"));
    }

    private Session getAssignedSessionForUpdate(User currentUser, Long sessionId) {
        Receptionist receptionist = getReceptionist(currentUser);
        Session session = sessionRepo.findByIdForUpdate(sessionId)
                .orElseThrow(() -> new BadRequest("Session not found"));
        ensureAssigned(receptionist, session);
        return session;
    }

    private void ensureAssigned(Receptionist receptionist, Session session) {
        Long sessionCenterId = session.getMedicalCenter().getId();
        boolean assigned = receptionist.getMedicalCenters().stream()
                .map(MedicalCenter::getId)
                .anyMatch(sessionCenterId::equals);
        if (!assigned) {
            throw new BadRequest("This session is not assigned to the authenticated receptionist");
        }
    }

    private ReceptionistSessionDTO toDTO(Session session) {
        ReceptionistSessionDTO dto = new ReceptionistSessionDTO();
        dto.setId(session.getId());
        dto.setSessionDate(session.getSessionDate());
        dto.setStartTime(session.getStartTime());
        dto.setEndTime(session.getEndTime());
        dto.setMaxPatients(session.getMaxPatients());
        dto.setCurrentNumber(session.getCurrentNumber());
        dto.setStatus(session.getStatus());
        dto.setStartedAt(session.getStartedAt());
        dto.setEndedAt(session.getEndedAt());
        dto.setMedicalCenterId(session.getMedicalCenter().getId());
        dto.setMedicalCenterName(session.getMedicalCenter().getName());
        dto.setDoctorName(session.getDoctor().getUser().getName());
        return dto;
    }
}
