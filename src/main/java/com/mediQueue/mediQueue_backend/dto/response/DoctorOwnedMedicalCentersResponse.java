package com.mediQueue.mediQueue_backend.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mediQueue.mediQueue_backend.entity.Session;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorOwnedMedicalCentersResponse {
    private Long id;
    private String name;

    private String address;

    private Double latitude;

    private Double longitude;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime opensAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime closesAt;


}
