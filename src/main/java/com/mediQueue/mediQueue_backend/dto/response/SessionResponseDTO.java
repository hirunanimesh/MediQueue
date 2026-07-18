package com.mediQueue.mediQueue_backend.dto.response;

import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SessionResponseDTO {

    private LocalDate sessionDate;

    private LocalTime startTime;


    private LocalTime endTime;


    private Integer maxPatients;


    private Integer currentNumber ;


    private SessionStatus status;

    private LocalDateTime startedAt;

    private LocalDateTime endedAt;
}
