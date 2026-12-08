package com.mediQueue.mediQueue_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class PatientBookingResponse {
    private Long id;
    private Integer number;
    private Long sessionId;
    private LocalDate sessionDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String medicalCenterName;
    private String doctorName;
    private SessionStatus status;
}
