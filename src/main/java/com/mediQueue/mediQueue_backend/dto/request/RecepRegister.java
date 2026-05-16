package com.mediQueue.mediQueue_backend.dto.request;

import lombok.Data;

@Data
public class RecepRegister {
    private Register register;

    private String firstName;
    private String lastName;
    private String phoneNumber;


}
