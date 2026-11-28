package com.mediQueue.mediQueue_backend.service;


import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterDTO;
import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterUpdateDTO;
import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.MedicalCenterResponse;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.User;

import java.util.ArrayList;

public interface MedicalCenterInterface {
    public MedicalCenterResponse saveMedicalCenter(MedicalCenterDTO medicalCenter , Doctor doctor);
    public String update(MedicalCenterUpdateDTO medicalCenterUpdateDTO, Long medicalCenterId , Long doctorId);
    public ArrayList<DoctorOwnedMedicalCentersResponse> getOwnedMedicalCenters(User user);
    public ArrayList<DoctorOwnedMedicalCentersResponse> getAssignedMedicalCenters(User user);
    public ArrayList<DoctorOwnedMedicalCentersResponse> getAllMedicalCenters();
}
