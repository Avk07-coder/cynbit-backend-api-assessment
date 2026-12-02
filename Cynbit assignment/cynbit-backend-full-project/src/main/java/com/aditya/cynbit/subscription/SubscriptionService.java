package com.aditya.cynbit.subscription;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class SubscriptionService {
    private final SubscriptionRepository repository;

    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public SubscriptionDto subscribe(String rawEmail) {
        String email = normalize(rawEmail);
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email is already subscribed");
        }
        return SubscriptionDto.from(repository.save(new Subscription(email)));
    }

    public Page<SubscriptionDto> list(Pageable pageable) {
        return repository.findAll(pageable).map(SubscriptionDto::from);
    }

    public SubscriptionDto getById(Long id) {
        return SubscriptionDto.from(findOrThrow(id));
    }

    @Transactional
    public void delete(Long id) {
        Subscription subscription = findOrThrow(id);
        repository.delete(subscription);
    }

    private Subscription findOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Subscription not found"));
    }

    private String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
