package com.innowise.prep.spring.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderItemRequest(
        @NotNull(message = "productId ist erforderlich")
        Long productId,

        @Min(value = 1, message = "quantity muss mindestens 1 sein")
        int quantity
) {
}
