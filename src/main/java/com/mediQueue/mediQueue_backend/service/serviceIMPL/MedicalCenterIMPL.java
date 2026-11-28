package com.mediQueue.mediQueue_backend.service.serviceIMPL;

import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterDTO;
import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterUpdateDTO;
import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.MedicalCenterResponse;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.repo.DoctorRepo;
import com.mediQueue.mediQueue_backend.repo.MedicalCenterRepo;
import com.mediQueue.mediQueue_backend.service.MedicalCenterInterface;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Service

public class MedicalCenterIMPL implements MedicalCenterInterface {
//    @Autowired
//    private ModelMapper modelMapper;
    @Autowired
    MedicalCenterRepo medicalCenterRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private DoctorRepo doctorRepo;

    @Override
    public MedicalCenterResponse saveMedicalCenter(MedicalCenterDTO medicalCenter, Doctor doctor) {
        MedicalCenter medicenter = modelMapper.map(medicalCenter, MedicalCenter.class);
        medicenter.setOwner(doctor);
        MedicalCenter SavedMediCent = medicalCenterRepo.save(medicenter);
        return modelMapper.map(SavedMediCent, MedicalCenterResponse.class);
    }

    @Override
    @Transactional
    public String update(MedicalCenterUpdateDTO medicalCenterUpdateDTO, Long medicalCenterId, Long doctorUserId) {
        MedicalCenter existingMedicalCenter = medicalCenterRepo.findById(medicalCenterId)
                .orElseThrow(() -> new RuntimeException("Medical Center not found with id: " + medicalCenterId));

        if (!existingMedicalCenter.getOwner().getUser().getId().equals(doctorUserId)) {
            throw new RuntimeException("Unauthorized: You are not the owner of this medical center.");
        }
        modelMapper.map(medicalCenterUpdateDTO, existingMedicalCenter);
        if(medicalCenterUpdateDTO.getDoctorIds() != null){
            Set<Doctor> doctors = new HashSet<>(
                    doctorRepo.findAllById(medicalCenterUpdateDTO.getDoctorIds())
            );
            for (Doctor doctor : existingMedicalCenter.getDoctors()) {
                doctor.getAssignedMedicalCenters().remove(existingMedicalCenter);
                doctorRepo.save(doctor);
            }
            existingMedicalCenter.getDoctors().clear();

            existingMedicalCenter.setDoctors(doctors);
            for (Doctor doc : doctors){
                doc.getAssignedMedicalCenters().add(existingMedicalCenter);
            }
            doctorRepo.saveAll(doctors);

        }

        medicalCenterRepo.save(existingMedicalCenter);

        return "Medical Center updated successfully.";

    }

    @Override
    public ArrayList<DoctorOwnedMedicalCentersResponse> getOwnedMedicalCenters(User user) {
        Doctor doc = doctorRepo.findByUser_Id(user.getId()).orElseThrow(() -> new RuntimeException("Doctor not found for user id: " + user.getId()));
        Set<MedicalCenter> ownedMedicalCenters = doc.getOwnedMedicalCenters();
        ArrayList<DoctorOwnedMedicalCentersResponse> list = new ArrayList<>();
        for (MedicalCenter medicalCenter : ownedMedicalCenters) {
            list.add(modelMapper.map(medicalCenter, DoctorOwnedMedicalCentersResponse.class));
        }
        return list;
    }

    @Override
    public ArrayList<DoctorOwnedMedicalCentersResponse> getAssignedMedicalCenters(User user) {
        Doctor doc = doctorRepo.findByUser_Id(user.getId()).orElseThrow(() -> new RuntimeException("Doctor not found for user id: " + user.getId()));
        Set<MedicalCenter> assignedMedicalCenters = doc.getAssignedMedicalCenters();
        ArrayList<DoctorOwnedMedicalCentersResponse> list = new ArrayList<>();
        for (MedicalCenter medicalCenter : assignedMedicalCenters) {
            list.add(modelMapper.map(medicalCenter, DoctorOwnedMedicalCentersResponse.class));
        }
        return list;
    }

    @Override
    public ArrayList<DoctorOwnedMedicalCentersResponse> getAllMedicalCenters() {
        Iterable<MedicalCenter> allMedicalCenters = medicalCenterRepo.findAll();
        ArrayList<DoctorOwnedMedicalCentersResponse> list = new ArrayList<>();
        for (MedicalCenter medicalCenter : allMedicalCenters) {
            list.add(modelMapper.map(medicalCenter, DoctorOwnedMedicalCentersResponse.class));
        }
        return list;
    }

}