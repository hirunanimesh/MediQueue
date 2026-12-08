package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.PatientBookingRequest;
import com.mediQueue.mediQueue_backend.dto.response.PatientBookingResponse;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.PatientBookingService;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController()
@RequestMapping("api/v1/patient")
public class Patient {
    private final PatientBookingService patientBookingService;

    public Patient(PatientBookingService patientBookingService) {
        this.patientBookingService = patientBookingService;
    }

    @GetMapping("/hello")
    public String helloPatient() {
        return "Hello Patient";
    }

    @PostMapping("/bookings")
    public ResponseEntity<StandardResponse> bookSession(@RequestBody PatientBookingRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }

        PatientBookingResponse booking = patientBookingService.bookSession(currentUser, request.getSessionId());
        return ResponseEntity.ok(new StandardResponse(200, "Success", booking));
    }

    @GetMapping("/bookings")
    public ResponseEntity<StandardResponse> getBookings() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }

        List<PatientBookingResponse> bookings = patientBookingService.getPatientBookings(currentUser);
        return ResponseEntity.ok(new StandardResponse(200, "Success", bookings));
    }
}
