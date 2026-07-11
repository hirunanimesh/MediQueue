package com.mediQueue.mediQueue_backend.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import lombok.*;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalCenterUpdateDTO {

    private String name;

    private String address;

    private Double latitude;

    private Double longitude;

    private LocalTime opensAt;

    private LocalTime closesAt;

    private Set<Long> doctorIds;

}
