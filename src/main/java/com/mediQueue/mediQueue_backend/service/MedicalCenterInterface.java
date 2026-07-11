package com.mediQueue.mediQueue_backend.service;


import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterDTO;
import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterUpdateDTO;
import com.mediQueue.mediQueue_backend.dto.response.MedicalCenterResponse;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;

public interface MedicalCenterInterface {
    public MedicalCenterResponse saveMedicalCenter(MedicalCenterDTO medicalCenter , Doctor doctor);
    public String update(MedicalCenterUpdateDTO medicalCenterUpdateDTO, Long medicalCenterId , Long doctorId);
}
