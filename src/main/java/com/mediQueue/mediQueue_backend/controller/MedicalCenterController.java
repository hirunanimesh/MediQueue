package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterDTO;
import com.mediQueue.mediQueue_backend.dto.request.MedicalCenterUpdateDTO;
import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.MedicalCenterResponse;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.repo.DoctorRepo;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.MedicalCenterIMPL;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/medical-center")
public class MedicalCenterController {
    @Autowired
    MedicalCenterIMPL medicalCenterIMPL;

    @Autowired
    DoctorRepo doctorRepo;

    @PostMapping("/create")
    public ResponseEntity<StandardResponse> createMedicalCenter(@RequestBody MedicalCenterDTO medicalCenter) {
        System.out.println("in controllr medicalCenter");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }

        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }

        Doctor doctor = doctorRepo.findByUser_Id(currentUser.getId()).orElse(null);
        if (doctor == null) {
            return ResponseEntity.status(403).body(new StandardResponse(403, "Forbidden", "User must be a doctor to create medical centers"));
        }

        try{
            MedicalCenterResponse res = medicalCenterIMPL.saveMedicalCenter(medicalCenter, doctor);



            return ResponseEntity.ok(new StandardResponse(200, "Success", res));
        }catch(Exception e){
            throw new BadRequest("Error creating medical center: " + e.getMessage());
        }
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<StandardResponse> updateMedicalCenter(@RequestBody MedicalCenterUpdateDTO medicalCenterUpdateDTO, @PathVariable("id") Long medicalCenterId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }

        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        Long CurrentUserId = currentUser.getId();

        String res = medicalCenterIMPL.update(medicalCenterUpdateDTO , medicalCenterId , CurrentUserId);
        return ResponseEntity.ok(new StandardResponse(200, "Success", res));
    }

    @GetMapping("/owned-medical-centers")
    public ResponseEntity<StandardResponse> ownedMedicalCenters() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }

        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        System.out.println("Current User ID: " + currentUser.getId());
        ArrayList<DoctorOwnedMedicalCentersResponse> ownedMedicalCenters = medicalCenterIMPL.getOwnedMedicalCenters(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", ownedMedicalCenters));
    }

    @GetMapping("/assigned-medical-centers")
    public ResponseEntity<StandardResponse> assignedMedicalCenters() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        ArrayList<DoctorOwnedMedicalCentersResponse> asignedMedicalCenters = medicalCenterIMPL.getAssignedMedicalCenters(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", asignedMedicalCenters));
    }

    @GetMapping("/all-medical-centers")
    public ResponseEntity<StandardResponse> allMedicalCenters() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        ArrayList<DoctorOwnedMedicalCentersResponse> allMedicalCenters = medicalCenterIMPL.getAllMedicalCenters();
        return ResponseEntity.ok(new StandardResponse(200, "Success", allMedicalCenters));
    }

}