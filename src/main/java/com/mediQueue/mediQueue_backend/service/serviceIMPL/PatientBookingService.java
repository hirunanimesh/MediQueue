package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.dto.response.PatientBookingResponse;
import com.mediQueue.mediQueue_backend.entity.Patient;
import com.mediQueue.mediQueue_backend.entity.PatientBooking;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.repo.PatientBookingRepo;
import com.mediQueue.mediQueue_backend.repo.PatientRepo;
import com.mediQueue.mediQueue_backend.repo.SessionRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class PatientBookingService {
    private final PatientBookingRepo patientBookingRepo;
    private final PatientRepo patientRepo;
    private final SessionRepo sessionRepo;

    public PatientBookingService(
            PatientBookingRepo patientBookingRepo,
            PatientRepo patientRepo,
            SessionRepo sessionRepo
    ) {
        this.patientBookingRepo = patientBookingRepo;
        this.patientRepo = patientRepo;
        this.sessionRepo = sessionRepo;
    }

    @Transactional
    public PatientBookingResponse bookSession(User currentUser, Long sessionId) {
        if (sessionId == null) {
            throw new BadRequest("Session is required");
        }

        Patient patient = patientRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new BadRequest("Patient profile not found for the authenticated user"));
        Session session = sessionRepo.findByIdForUpdate(sessionId)
                .orElseThrow(() -> new BadRequest("Session not found"));

        if (patientBookingRepo.existsByPatient_IdAndSession_Id(patient.getId(), sessionId)) {
            throw new BadRequest("You already have a booking for this session");
        }

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        if (session.getStatus() != SessionStatus.UPCOMING
                || session.getSessionDate().isBefore(today)
                || (session.getSessionDate().isEqual(today) && session.getStartTime().isBefore(now))) {
            throw new BadRequest("This session is no longer available to book");
        }

        Integer maximumNumber = patientBookingRepo.findMaximumNumberBySessionId(sessionId);
        int nextNumber = maximumNumber + 1;
        if (nextNumber > session.getMaxPatients()) {
            throw new BadRequest("This session is full");
        }

        PatientBooking booking = new PatientBooking();
        booking.setPatient(patient);
        booking.setSession(session);
        booking.setDoctor(session.getDoctor());
        booking.setMedicalCenter(session.getMedicalCenter());
        booking.setNumber(nextNumber);
        PatientBooking savedBooking = patientBookingRepo.save(booking);

        String doctorName = session.getDoctor().getFirstName() + " " + session.getDoctor().getLastName();
        return new PatientBookingResponse(
                savedBooking.getId(),
                savedBooking.getNumber(),
                session.getId(),
                session.getSessionDate(),
                session.getStartTime(),
                session.getEndTime(),
                session.getMedicalCenter().getName(),
                doctorName.trim(),
                session.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public List<PatientBookingResponse> getPatientBookings(User currentUser) {
        Patient patient = patientRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new BadRequest("Patient profile not found for the authenticated user"));
        return patientBookingRepo
                .findAllByPatient_IdOrderBySession_SessionDateAscSession_StartTimeAsc(patient.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PatientBookingResponse toResponse(PatientBooking booking) {
        Session session = booking.getSession();
        String doctorName = session.getDoctor().getFirstName() + " " + session.getDoctor().getLastName();
        return new PatientBookingResponse(
                booking.getId(),
                booking.getNumber(),
                session.getId(),
                session.getSessionDate(),
                session.getStartTime(),
                session.getEndTime(),
                session.getMedicalCenter().getName(),
                doctorName.trim(),
                session.getStatus()
        );
    }
}
