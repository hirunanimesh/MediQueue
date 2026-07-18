package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.SessionTemplateDTO;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.service.serviceIMPL.SessionTemplateIMPL;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/session-template")
public class SessionTemplate {
    @Autowired
    SessionTemplateIMPL sessionTemplateIMPL;
    @PostMapping("/create")

    public ResponseEntity<StandardResponse> createSessionTemplate(@RequestBody SessionTemplateDTO sessionTemplate) {
        System.out.println("SessionTemplate creation");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "User is not authenticated"));
        }

        if (!(auth.getPrincipal() instanceof User currentUser)) {
            return ResponseEntity.status(401).body(new StandardResponse(401, "Unauthorized", "Invalid user principal"));
        }
        String message = sessionTemplateIMPL.createSessionTemplate(sessionTemplate, currentUser);

        return ResponseEntity.ok(new StandardResponse(200, message, sessionTemplate));

    }
}
