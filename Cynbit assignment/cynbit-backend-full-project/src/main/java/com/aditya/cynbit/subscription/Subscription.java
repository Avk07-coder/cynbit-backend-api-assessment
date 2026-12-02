package com.aditya.cynbit.subscription;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "subscriptions",
       uniqueConstraints = @UniqueConstraint(name = "uk_subscription_email", columnNames = "email"))
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected Subscription() {}

    public Subscription(String email) {
        this.email = email;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public Instant getCreatedAt() { return createdAt; }
}
