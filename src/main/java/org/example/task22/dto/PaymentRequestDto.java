package org.example.task22.dto;

import java.math.BigDecimal;

public class PaymentRequestDto {
    private Long userId;
    private BigDecimal amount;

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
