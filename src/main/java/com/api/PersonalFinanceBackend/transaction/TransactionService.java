package com.api.PersonalFinanceBackend.transaction;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.api.PersonalFinanceBackend.transaction.dtos.TransactionRequest;
import com.api.PersonalFinanceBackend.transaction.dtos.TransactionResponse;

@Service
public class TransactionService {

    private TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    private TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(
            transaction.getId(),
            transaction.getAmount(),
            transaction.getDescription(),
            transaction.getType(),
            transaction.getCreatedAt()
        );
    }

    public TransactionResponse create(TransactionRequest request) {

        Transaction transaction = new Transaction();

        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setType(request.type());

        

        return toResponse(repository.save(transaction));
    }

    public List<TransactionResponse> findAll() {

        return repository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();

    }

    public List<TransactionResponse> findBetweenDates(LocalDate startDate, LocalDate endDate) {

        return repository.findBetweenDates(startDate, endDate)
                .stream()
                .map(this::toResponse)
                .toList();

    }

    public boolean delete(Long id) {

        if(repository.existsById(id)) {
            repository.deleteById(id);

            return true;
        }

        return false;

    }
    
}
