package com.mediQueue.mediQueue_backend.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class RecepRegister {
    private Register register;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private List<Long> medicalCenterIds;

}
