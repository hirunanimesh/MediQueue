package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.dto.response.SessionResponseDTO;
import com.mediQueue.mediQueue_backend.dto.response.UpcomingSessionResponseDTO;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Session;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import com.mediQueue.mediQueue_backend.repo.SessionRepo;
import com.mediQueue.mediQueue_backend.repo.PatientBookingRepo;
import com.mediQueue.mediQueue_backend.service.SessionInterface;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class SessionIMPL implements SessionInterface {
    @Autowired
    SessionRepo  sessionRepo;
    @Autowired
    PatientBookingRepo patientBookingRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<SessionResponseDTO> getSessionsByMedicalCenter(long id) {
        List<Session> sessions = sessionRepo.findAllByMedicalCenter_Id(id);
        List<SessionResponseDTO> sessionResponseDTOS = new ArrayList<>();
        for (Session session : sessions){
            sessionResponseDTOS.add(modelMapper.map(session, SessionResponseDTO.class));
        }
        return sessionResponseDTOS;
    }

    @Override
    public List<UpcomingSessionResponseDTO> getUpcomingSessionsByMedicalCenter(long id) {
        List<Session> sessions = sessionRepo.findUpcomingByMedicalCenter(
                id, SessionStatus.UPCOMING, LocalDate.now(), LocalTime.now());
        List<UpcomingSessionResponseDTO> response = new ArrayList<>();
        for (Session session : sessions) {
            UpcomingSessionResponseDTO sessionResponse = modelMapper.map(session, UpcomingSessionResponseDTO.class);
            sessionResponse.setBookedCount(patientBookingCount(session.getId()));
            response.add(sessionResponse);
        }
        return response;
    }

    private long patientBookingCount(Long sessionId) {
        return patientBookingRepo.countBySession_Id(sessionId);
    }
}
