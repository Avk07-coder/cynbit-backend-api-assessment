package com.aditya.cynbit.subscription;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
