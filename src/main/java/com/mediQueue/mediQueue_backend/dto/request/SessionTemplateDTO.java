package com.mediQueue.mediQueue_backend.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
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
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime startTime;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime endTime;
    private int maxPatients;
    private boolean active;

}
