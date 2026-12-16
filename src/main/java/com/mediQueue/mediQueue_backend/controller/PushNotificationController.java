package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.PushTokenRequest;
import com.mediQueue.mediQueue_backend.entity.PushNotificationToken;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import com.mediQueue.mediQueue_backend.service.PushNotificationTokenService;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/notifications")
public class PushNotificationController {
    private final PushNotificationTokenService tokenService;

    public PushNotificationController(PushNotificationTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/tokens")
    public ResponseEntity<StandardResponse> registerToken(
            @RequestBody PushTokenRequest request,
            Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof User currentUser)) {
            throw new Unauthorized("Authentication is required");
        }

        PushNotificationToken saved = tokenService.registerToken(currentUser, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new StandardResponse(
                HttpStatus.CREATED.value(),
                "Push token registered",
                Map.of("id", saved.getId())
        ));
    }
}
