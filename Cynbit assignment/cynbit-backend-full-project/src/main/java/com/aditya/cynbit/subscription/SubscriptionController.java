package com.aditya.cynbit.subscription;

import com.aditya.cynbit.common.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/subscriptions")
@Validated
public class SubscriptionController {
    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SubscriptionDto>> subscribe(
            @Valid @RequestBody SubscriptionRequest request) {
        SubscriptionDto created = service.subscribe(request.email());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of("Subscription created successfully", created));
    }

    @GetMapping
    public ApiResponse<Map<String, Object>> list(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {
        var result = service.list(PageRequest.of(page, size));
        return ApiResponse.of("Subscriptions retrieved successfully", Map.of(
                "items", result.getContent(),
                "page", result.getNumber(),
                "size", result.getSize(),
                "totalElements", result.getTotalElements(),
                "totalPages", result.getTotalPages()
        ));
    }

    @GetMapping("/{id}")
    public ApiResponse<SubscriptionDto> getById(@PathVariable @Min(1) Long id) {
        return ApiResponse.of("Subscription retrieved successfully", service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable @Min(1) Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.of("Subscription deleted successfully", null));
    }
}
