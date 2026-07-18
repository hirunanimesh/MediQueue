package com.mediQueue.mediQueue_backend.service;

import com.mediQueue.mediQueue_backend.dto.request.SessionTemplateDTO;
import com.mediQueue.mediQueue_backend.entity.User;

public interface SessionTemplateServiceInterface {
    public String createSessionTemplate(SessionTemplateDTO sessionTemplate , User currentUser);
}
