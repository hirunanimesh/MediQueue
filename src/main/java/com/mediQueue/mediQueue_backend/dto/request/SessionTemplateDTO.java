package com.mediQueue.mediQueue_backend.dto.request;

import com.mediQueue.mediQueue_backend.entity.ENUM.DayOfWeek;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SessionTemplateDTO {
    private long medicalCenterId;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private int maxPatients;
    private boolean active;

}
