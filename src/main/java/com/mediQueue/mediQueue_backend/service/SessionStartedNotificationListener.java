package com.mediQueue.mediQueue_backend.service;

import com.mediQueue.mediQueue_backend.event.SessionStartedEvent;
import com.mediQueue.mediQueue_backend.repo.PatientBookingRepo;
import com.mediQueue.mediQueue_backend.repo.PushNotificationTokenRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;
import java.util.Objects;

@Component
public class SessionStartedNotificationListener {
    private static final Logger logger = LoggerFactory.getLogger(SessionStartedNotificationListener.class);

    private final PatientBookingRepo patientBookingRepo;
    private final PushNotificationTokenRepo pushNotificationTokenRepo;
    private final ExpoPushNotificationService expoPushNotificationService;

    public SessionStartedNotificationListener(
            PatientBookingRepo patientBookingRepo,
            PushNotificationTokenRepo pushNotificationTokenRepo,
            ExpoPushNotificationService expoPushNotificationService
    ) {
        this.patientBookingRepo = patientBookingRepo;
        this.pushNotificationTokenRepo = pushNotificationTokenRepo;
        this.expoPushNotificationService = expoPushNotificationService;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onSessionStarted(SessionStartedEvent event) {
        List<Long> userIds = patientBookingRepo.findDistinctUserIdsBySessionId(event.sessionId()).stream()
                .filter(Objects::nonNull)
                .toList();
        if (userIds.isEmpty()) {
            logger.info("No patient bookings found for started session {}", event.sessionId());
            return;
        }

        List<String> tokens = pushNotificationTokenRepo.findAllByUser_IdIn(userIds).stream()
                .map(token -> token.getExpoPushToken())
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        expoPushNotificationService.sendSessionStarted(tokens, event.sessionId());
    }
}
