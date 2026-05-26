package com.mediQueue.mediQueue_backend.dto.request;

import lombok.Data;

@Data
public class DoctorRegister {
    private Register register;
    private String firstName;
    private String lastName;
    private String specialized_area;
    private String hospital;
    private int experience_years;
    private String phone_number;
    private String profile_picture;
}
