package com.mediQueue.mediQueue_backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ExpoPushNotificationService {
    private static final Logger logger = LoggerFactory.getLogger(ExpoPushNotificationService.class);
    private static final String EXPO_PUSH_URL = "https://exp.host/--/api/v2/push/send";
    private static final int EXPO_MAX_BATCH_SIZE = 100;

    private final RestClient restClient;

    public ExpoPushNotificationService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    public void sendSessionStarted(List<String> expoPushTokens, Long sessionId) {
        if (expoPushTokens.isEmpty()) return;

        List<Map<String, Object>> messages = expoPushTokens.stream()
                .map(token -> Map.<String, Object>of(
                        "to", token,
                        "title", "Session started",
                        "body", "Your session has started",
                        "data", Map.of("sessionId", sessionId)
                ))
                .toList();

        for (int start = 0; start < messages.size(); start += EXPO_MAX_BATCH_SIZE) {
            List<Map<String, Object>> batch = new ArrayList<>(messages.subList(
                    start,
                    Math.min(start + EXPO_MAX_BATCH_SIZE, messages.size())
            ));
            try {
                restClient.post()
                        .uri(EXPO_PUSH_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .body(batch)
                        .retrieve()
                        .toBodilessEntity();
                logger.info("Submitted session-started push notifications for session {} to {} device(s)",
                        sessionId, batch.size());
            } catch (Exception exception) {
                logger.warn("Could not submit session-started push notifications for session {}", sessionId,
                        exception);
            }
        }
    }
}
