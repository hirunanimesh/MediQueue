package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.PushNotificationToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Collection;
import java.util.List;

public interface PushNotificationTokenRepo extends JpaRepository<PushNotificationToken, Long> {
    Optional<PushNotificationToken> findByExpoPushToken(String expoPushToken);

    List<PushNotificationToken> findAllByUser_IdIn(Collection<Long> userIds);
}
