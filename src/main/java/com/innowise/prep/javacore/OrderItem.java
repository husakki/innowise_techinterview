package com.innowise.prep.javacore;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Java 21 Record: automatisch unveränderlich (immutable), generiert equals(), hashCode(), toString().
 */
public record OrderItem(String productName, int quantity, BigDecimal unitPrice) {

    public OrderItem {
        Objects.requireNonNull(productName, "productName darf nicht null sein");
        Objects.requireNonNull(unitPrice, "unitPrice darf nicht null sein");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity muss > 0 sein");
        }
        if (unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("unitPrice darf nicht negativ sein");
        }
    }

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
