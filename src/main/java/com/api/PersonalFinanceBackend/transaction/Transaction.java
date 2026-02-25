package com.api.PersonalFinanceBackend.transaction;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import com.api.PersonalFinanceBackend.transaction.type.TransactionType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Min(value = 1, message="Transação deve ter o valor mínimo de 1")
    private float amount;
    private String description;
    @NotNull(message = "Tipo de transação é necessário")
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    @CreationTimestamp
    private Instant createdAt;

    public Transaction(float amount, String description, TransactionType type) {
        this.amount = amount;
        this.description = description;
        this.type = type;
    }
}
