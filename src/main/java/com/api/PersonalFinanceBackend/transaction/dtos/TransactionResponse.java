package com.api.PersonalFinanceBackend.transaction.dtos;

import java.time.Instant;

import com.api.PersonalFinanceBackend.transaction.type.TransactionType;

public record TransactionResponse(Long id, float amount, String description, TransactionType type, Instant createdAt) {
}
