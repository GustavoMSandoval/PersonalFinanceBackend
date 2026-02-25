package com.api.PersonalFinanceBackend.transaction.dtos;

import com.api.PersonalFinanceBackend.transaction.type.TransactionType;

public record TransactionRequest(float amount, String description, TransactionType type) {
}