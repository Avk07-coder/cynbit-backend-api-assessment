package com.aditya.cynbit.subscription;

import java.time.Instant;

public record SubscriptionDto(Long id, String email, Instant createdAt) {
    public static SubscriptionDto from(Subscription subscription) {
        return new SubscriptionDto(subscription.getId(),
                subscription.getEmail(), subscription.getCreatedAt());
    }
}
