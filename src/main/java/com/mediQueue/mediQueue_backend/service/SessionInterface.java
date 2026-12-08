package com.mediQueue.mediQueue_backend.service;

import com.mediQueue.mediQueue_backend.dto.response.SessionResponseDTO;
import com.mediQueue.mediQueue_backend.dto.response.UpcomingSessionResponseDTO;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;

import java.util.List;

public interface SessionInterface {
    public List<SessionResponseDTO> getSessionsByMedicalCenter(long id);
    public List<UpcomingSessionResponseDTO> getUpcomingSessionsByMedicalCenter(long id);
}
