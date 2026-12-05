package com.innowise.prep.javacore;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * Übung 1.2: Immutability mit Java 21 Records.
 *
 * Hinweis fürs Interview:
 * Ein Record macht Felder 'final', aber eine übergebene ArrayList bliebe von außen veränderbar!
 * Erst eine defensive Kopie (List.copyOf(items)) macht das Objekt wirklich unveränderlich.
 */
public record OrderSummary(
        String orderNumber,
        String customerEmail,
        OrderStatus status,
        List<OrderItem> items
) {

    public OrderSummary {
        Objects.requireNonNull(orderNumber, "orderNumber darf nicht null sein");
        Objects.requireNonNull(customerEmail, "customerEmail darf nicht null sein");
        Objects.requireNonNull(status, "status darf nicht null sein");
        Objects.requireNonNull(items, "items darf nicht null sein");
        // TODO (Aufgabe 1.2): Ersetze die nächste Zeile durch eine echte defensive Kopie (List.copyOf(items)),
        // damit nachträgliche Änderungen an der ursprünglichen Liste dieses OrderSummary nicht verändern.
        items = items;
    }

    public BigDecimal totalAmount() {
        return items.stream()
                .map(OrderItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
