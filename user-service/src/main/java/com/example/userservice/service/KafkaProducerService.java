package com.example.userservice.service;

import com.example.userservice.dto.UserEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String USER_EVENTS_TOPIC = "user-events";

    public void sendUserEvent(UserEvent userEvent) {
        try {
            log.info("Sending user event to topic '{}': {} for user: {}",
                    USER_EVENTS_TOPIC, userEvent.getEventType(), userEvent.getUserEmail());

            String key = String.valueOf(userEvent.getUserId());

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(USER_EVENTS_TOPIC, key, userEvent);

            future.whenComplete((result, ex) -> {
                if (ex == null) {
                    log.info("✅ Event sent successfully to partition {} at offset {}",
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset());
                } else {
                    log.error("❌ Failed to send event: {}", ex.getMessage());
                }
            });

        } catch (Exception e) {
            log.error("Error sending Kafka message: {}", e.getMessage(), e);
        }
    }
}