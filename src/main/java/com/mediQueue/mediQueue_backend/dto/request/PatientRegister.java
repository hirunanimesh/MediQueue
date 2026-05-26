package com.mediQueue.mediQueue_backend.dto.request;

import com.mediQueue.mediQueue_backend.entity.ENUM.Role;
import lombok.Data;

@Data
public class PatientRegister {
    private Register register;
    private String first_Name;
    private String last_name;
    private String phone_number;
    private String address;
    private String profile_picture;

}

