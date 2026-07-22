package com.bank.accountservice.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;

public class AmountRequest {

    @DecimalMin(value = "1.0", message = "Amount must be greater than zero")
    private BigDecimal amount;

    public AmountRequest() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}