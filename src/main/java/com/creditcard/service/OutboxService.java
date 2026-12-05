package com.creditcard.service;

import com.creditcard.dto.ApplicationEventMessage;
import com.creditcard.entity.OutboxEvent;
import com.creditcard.repository.OutboxEventRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class OutboxService {

    private final OutboxEventRepository outboxRepository;
    private final ObjectMapper objectMapper;
    private final String topic;

    public OutboxService(OutboxEventRepository outboxRepository,
                         ObjectMapper objectMapper,
                         @Value("${app.kafka.topic.application-events:application-events}") String topic) {
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    @Transactional
    public void enqueue(String eventType, String userId, Long customerId,
                        Long applicationId, String applicationStatus) {
        String eventId = UUID.randomUUID().toString();
        ApplicationEventMessage payload = new ApplicationEventMessage(
                eventId, eventType, userId, customerId, applicationId, applicationStatus, Instant.now());

        OutboxEvent event = new OutboxEvent();
        event.setId(eventId);
        event.setTopic(topic);
        event.setEventKey(userId);
        event.setEventType(eventType);
        event.setCreatedAt(LocalDateTime.now());
        event.setAttempts(0);
        try {
            event.setPayload(objectMapper.writeValueAsString(payload));
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not serialize outbox event " + eventId, exception);
        }

        outboxRepository.save(event);
    }
}
