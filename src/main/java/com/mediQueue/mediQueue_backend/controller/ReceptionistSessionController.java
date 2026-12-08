package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.ReceptionistSessionService;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/receptionist/sessions")
public class ReceptionistSessionController {
    private final ReceptionistSessionService receptionistSessionService;

    public ReceptionistSessionController(ReceptionistSessionService receptionistSessionService) {
        this.receptionistSessionService = receptionistSessionService;
    }

    @GetMapping
    public ResponseEntity<StandardResponse> getUpcomingSessions(
            Authentication authentication,
            @RequestParam(required = false) Long medicalCenterId
    ) {
        User currentUser = getCurrentUser(authentication);
        return ResponseEntity.ok(new StandardResponse(
                200,
                "Success",
                receptionistSessionService.getUpcomingSessions(currentUser, medicalCenterId)
        ));
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<StandardResponse> getSession(
            Authentication authentication,
            @PathVariable Long sessionId
    ) {
        return ResponseEntity.ok(new StandardResponse(
                200,
                "Success",
                receptionistSessionService.getSession(getCurrentUser(authentication), sessionId)
        ));
    }

    @PostMapping("/{sessionId}/start")
    public ResponseEntity<StandardResponse> startSession(
            Authentication authentication,
            @PathVariable Long sessionId
    ) {
        return ResponseEntity.ok(new StandardResponse(
                200,
                "Success",
                receptionistSessionService.startSession(getCurrentUser(authentication), sessionId)
        ));
    }

    @PostMapping("/{sessionId}/next")
    public ResponseEntity<StandardResponse> nextPatient(
            Authentication authentication,
            @PathVariable Long sessionId
    ) {
        return ResponseEntity.ok(new StandardResponse(
                200,
                "Success",
                receptionistSessionService.nextPatient(getCurrentUser(authentication), sessionId)
        ));
    }

    @PostMapping("/{sessionId}/end")
    public ResponseEntity<StandardResponse> endSession(
            Authentication authentication,
            @PathVariable Long sessionId
    ) {
        return ResponseEntity.ok(new StandardResponse(
                200,
                "Success",
                receptionistSessionService.endSession(getCurrentUser(authentication), sessionId)
        ));
    }

    private User getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof User currentUser)) {
            throw new Unauthorized("A valid authenticated user is required");
        }
        return currentUser;
    }
}
