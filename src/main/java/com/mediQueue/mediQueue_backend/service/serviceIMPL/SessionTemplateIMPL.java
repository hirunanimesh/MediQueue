package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.controller.SessionTemplate;
import com.mediQueue.mediQueue_backend.dto.request.SessionTemplateDTO;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.SessionTemplates;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.repo.DoctorRepo;
import com.mediQueue.mediQueue_backend.repo.MedicalCenterRepo;
import com.mediQueue.mediQueue_backend.repo.SessionTemplateRepo;
import com.mediQueue.mediQueue_backend.service.SessionTemplateServiceInterface;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SessionTemplateIMPL implements SessionTemplateServiceInterface {
    @Autowired
    SessionTemplateRepo sessionTemplateRepo;
    @Autowired
    DoctorRepo doctorRepo;
    @Autowired
    MedicalCenterRepo medicalCenterRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String createSessionTemplate(SessionTemplateDTO sessionTemplateDTO, User currentUser) {
        System.out.println("in service createSessionTemplate");
        Doctor doctor = doctorRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found for the current user"));

        MedicalCenter medicalCenter = medicalCenterRepo.findById(sessionTemplateDTO.getMedicalCenterId())
                .orElseThrow(() -> new RuntimeException("Medical Center not found with id: " + sessionTemplateDTO.getMedicalCenterId()));
        SessionTemplates sessionTemplate = modelMapper.map(sessionTemplateDTO, SessionTemplates.class);
        sessionTemplate.setDoctor(doctor);
        sessionTemplate.setMedicalCenter(medicalCenter);
        sessionTemplate.setId(null);
        sessionTemplateRepo.save(sessionTemplate);
        return "Session template created successfully";
    }
}
