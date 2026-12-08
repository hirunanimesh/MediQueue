package com.mediQueue.mediQueue_backend.dto.response;

import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
public class UpcomingSessionResponseDTO {
    private Long id;
    private LocalDate sessionDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer maxPatients;
    private Integer currentNumber;
    private Long bookedCount;
    private SessionStatus status;
}
