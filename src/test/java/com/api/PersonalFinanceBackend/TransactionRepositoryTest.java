package com.api.PersonalFinanceBackend;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;
import com.api.PersonalFinanceBackend.transaction.Transaction;
import com.api.PersonalFinanceBackend.transaction.TransactionRepository;
import com.api.PersonalFinanceBackend.transaction.type.TransactionType;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository repository;

    @Test
    void shouldFindTransactionsBetweenDates() {
        // Tente preencher todos os campos que sua classe Transaction exige
        Transaction t1 = new Transaction();
        t1.setAmount(100.0f);
        t1.setDescription("Salário");
        t1.setType(TransactionType.INCOME);
        t1.setCreatedAt(Instant.now()); // Verifique se sua entidade tem esse campo!

        repository.save(t1);
        repository.flush(); // Força o Hibernate a tentar salvar AGORA para mostrar o erro

        LocalDate start = LocalDate.now().minusDays(1);
        LocalDate end = LocalDate.now().plusDays(1);
        List<Transaction> result = repository.findBetweenDates(start, end);

        assertThat(result).hasSize(1);
    }
}