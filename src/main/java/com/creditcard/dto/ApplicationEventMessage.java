package com.creditcard.dto;

import java.time.Instant;

public record ApplicationEventMessage(
        String eventId,
        String eventType,
        String userId,
        Long customerId,
        Long applicationId,
        String applicationStatus,
        Instant occurredAt) {
}
