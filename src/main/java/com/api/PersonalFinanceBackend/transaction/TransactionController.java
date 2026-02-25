package com.api.PersonalFinanceBackend.transaction;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.api.PersonalFinanceBackend.transaction.dtos.TransactionRequest;
import com.api.PersonalFinanceBackend.transaction.dtos.TransactionResponse;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"})
public class TransactionController {
    
    private TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> create(@RequestBody TransactionRequest request, UriComponentsBuilder ucb) {

        TransactionResponse newTransactionResponse = service.create(request);

        URI locationOfNewTransactionRequest = ucb
            .path("/api/transactions/{id}")
            .buildAndExpand(newTransactionResponse.id())
            .toUri();

        return ResponseEntity.created(locationOfNewTransactionRequest).build();

    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> findAll() {

        List<TransactionResponse> list  = service.findAll();

        return ResponseEntity.ok(list);

    }

    @GetMapping("/betweenDates")
    public ResponseEntity<List<TransactionResponse>> findBetweenDates(
        @RequestParam("startDate") LocalDate startDate, 
        @RequestParam("endDate") LocalDate endDate) {

        List<TransactionResponse> list = service.findBetweenDates(startDate, endDate);

        return ResponseEntity.ok(list);

    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if(service.delete(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();

    }

}
