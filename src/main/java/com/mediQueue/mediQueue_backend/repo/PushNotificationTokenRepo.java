package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.PushNotificationToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PushNotificationTokenRepo extends JpaRepository<PushNotificationToken, Long> {
    Optional<PushNotificationToken> findByExpoPushToken(String expoPushToken);
}
