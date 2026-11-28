package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.RequestDTO;
import com.mediQueue.mediQueue_backend.dto.response.DoctorOwnedMedicalCentersResponse;
import com.mediQueue.mediQueue_backend.dto.response.ReqResDTO;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.DoctorIMPL;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/doctor")
public class Doctor {
    @Autowired
    DoctorIMPL doctorIMPL;

    @GetMapping("/hello")
    public String helloDoctor() {
        return "Hello Doctor hiruna";
    }

    @GetMapping("/getReqMedicalCenters")
    public ResponseEntity<StandardResponse> getReqMedicalCenters() {
        // Implement the logic to retrieve the required medical centers for the doctor
        // For now, returning a placeholder response
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        ArrayList<DoctorOwnedMedicalCentersResponse> reqMedCenters = doctorIMPL.getReqMedicalCenters(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", reqMedCenters));
    }

    @PostMapping("/request")
    public ResponseEntity<StandardResponse> requestMedicalCenter(@RequestBody RequestDTO reqDTO) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        String result = doctorIMPL.requestMedicalCenter(currentUser, reqDTO.getMedicalCenterId());
        // Implement the logic to handle the request for a medical center
        // For now, returning a placeholder response
        return ResponseEntity.ok(new StandardResponse(200, "Success", "Request for medical center submitted successfully"));
    }

    @GetMapping("/getRequests")
    public ResponseEntity<StandardResponse> getRequests() {
        // Implement the logic to retrieve the required medical centers for the doctor
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        ArrayList<ReqResDTO> reqResDTOs = doctorIMPL.getRequests(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", reqResDTOs));

    }

    @GetMapping("/incomingRequests")
    public ResponseEntity<StandardResponse> getIncomingRequests() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }

        ArrayList<ReqResDTO> requests = doctorIMPL.getIncomingRequests(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", requests));
    }

    @PatchMapping("/solveRequest/{requestId}/{status}")
    public ResponseEntity<StandardResponse> solveRequest(@PathVariable Long requestId, @PathVariable String status) {
        // Implement the logic to solve the request for a medical center
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        String result = doctorIMPL.solveRequest(currentUser, requestId, status);
        return ResponseEntity.ok(new StandardResponse(200, "Success", result));
    }
}
