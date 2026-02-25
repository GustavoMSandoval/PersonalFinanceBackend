package com.api.PersonalFinanceBackend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import com.api.PersonalFinanceBackend.transaction.TransactionController;
import com.api.PersonalFinanceBackend.transaction.TransactionService;

@WebMvcTest(TransactionController.class)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransactionService service; // Simula o service

    @Test
    void shouldReturnOkForBetweenDates() throws Exception {
        // Simular o comportamento do service
        when(service.findBetweenDates(any(), any())).thenReturn(List.of());

        mockMvc.perform(get("/api/transactions/betweenDates")
                .param("startDate", "2026-01-01")
                .param("endDate", "2026-01-31"))
                .andExpect(status().isOk()); // Verifica se o status é 200
    }
    
}