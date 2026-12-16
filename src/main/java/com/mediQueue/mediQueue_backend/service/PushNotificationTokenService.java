package com.mediQueue.mediQueue_backend.service;

import com.mediQueue.mediQueue_backend.dto.request.PushTokenRequest;
import com.mediQueue.mediQueue_backend.entity.PushNotificationToken;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.repo.PushNotificationTokenRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PushNotificationTokenService {
    private final PushNotificationTokenRepo tokenRepo;

    public PushNotificationTokenService(PushNotificationTokenRepo tokenRepo) {
        this.tokenRepo = tokenRepo;
    }

    @Transactional
    public PushNotificationToken registerToken(User user, PushTokenRequest request) {
        if (request == null || request.getExpoPushToken() == null || request.getExpoPushToken().isBlank()) {
            throw new BadRequest("Expo push token is required");
        }

        String expoPushToken = request.getExpoPushToken().trim();
        PushNotificationToken token = tokenRepo.findByExpoPushToken(expoPushToken)
                .orElseGet(PushNotificationToken::new);
        token.setExpoPushToken(expoPushToken);
        token.setUser(user);
        return tokenRepo.save(token);
    }
}
