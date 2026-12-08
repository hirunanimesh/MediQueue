package com.mediQueue.mediQueue_backend.dto.response;

import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
public class ReceptionistSessionDTO {
    private Long id;
    private LocalDate sessionDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer maxPatients;
    private Integer currentNumber;
    private SessionStatus status;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private Long medicalCenterId;
    private String medicalCenterName;
    private String doctorName;
}
