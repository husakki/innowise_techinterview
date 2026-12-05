package com.innowise.prep.spring.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Request-DTO als Java 21 Record für POST /api/orders.
 * Hinweis fürs Interview: Warum DTO statt direkt die JPA-Entity im Controller?
 * 1. Entkopplung von API-Vertrag und Datenbank-Schema
 * 2. Schutz vor Over-Posting / Mass Assignment
 * 3. Vermeidung von LazyInitializationException & Endlosschleifen bei Jackson-Serialisierung
 */
public record CreateOrderRequest(
        @NotNull(message = "userId ist erforderlich")
        Long userId,

        @NotEmpty(message = "Mindestens eine Bestellposition ist erforderlich")
        List<@Valid OrderItemRequest> items
) {
}
