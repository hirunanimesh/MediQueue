package com.mediQueue.mediQueue_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MedicalCenterResponse {
    private Long id;
    private String name;
    private String address;

    private List<DoctorResponse> doctors;
}
