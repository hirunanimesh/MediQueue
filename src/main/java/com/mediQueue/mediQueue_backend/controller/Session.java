package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.response.SessionResponseDTO;
import com.mediQueue.mediQueue_backend.dto.response.UpcomingSessionResponseDTO;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.repo.SessionRepo;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.SessionIMPL;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.hibernate.internal.SessionImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/session")
public class Session {
    @Autowired
    private SessionIMPL sessionService;

    @GetMapping("/{id}")
    public ResponseEntity<StandardResponse> getSessionByMedicalCenterId(@PathVariable Long id){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        List<SessionResponseDTO> sessions = sessionService.getSessionsByMedicalCenter(id);
        return ResponseEntity.ok(new StandardResponse(200, "Success", sessions));
    }

    @GetMapping("/upcoming/{id}")
    public ResponseEntity<StandardResponse> getUpcomingSessionsByMedicalCenterId(@PathVariable Long id){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }
        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        List<UpcomingSessionResponseDTO> sessions = sessionService.getUpcomingSessionsByMedicalCenter(id);
        return ResponseEntity.ok(new StandardResponse(200, "Success", sessions));
    }

}
