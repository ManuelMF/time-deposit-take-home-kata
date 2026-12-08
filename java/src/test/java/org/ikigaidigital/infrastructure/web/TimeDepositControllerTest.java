package org.ikigaidigital.infrastructure.web;

import org.ikigaidigital.application.port.inbound.GetTimeDepositsUseCase;
import org.ikigaidigital.application.port.inbound.UpdateBalancesUseCase;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TimeDepositControllerTest {
    private GetTimeDepositsUseCase getUseCase;
    private UpdateBalancesUseCase updateUseCase;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        getUseCase = mock(GetTimeDepositsUseCase.class);
        updateUseCase = mock(UpdateBalancesUseCase.class);
        Clock clock = Clock.fixed(
                Instant.parse("2026-12-08T12:00:00Z"), ZoneOffset.UTC);
        mockMvc = MockMvcBuilders.standaloneSetup(
                new TimeDepositController(getUseCase, updateUseCase, clock)).build();
    }

    @Test
    void getReturnsDeposits() throws Exception {
        TimeDeposit deposit = new TimeDeposit(
                1, "basic", 1000.00, LocalDate.of(2025, 1, 1));
        when(getUseCase.getAllTimeDeposits()).thenReturn(List.of(deposit));

        mockMvc.perform(get("/api/v1/time-deposits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].planType").value("basic"))
                .andExpect(jsonPath("$[0].balance").value(1000.00));
    }

    @Test
    void postUsesExplicitDate() throws Exception {
        mockMvc.perform(post("/api/v1/time-deposits/update-balances")
                        .param("date", "2026-11-30"))
                .andExpect(status().isNoContent());

        verify(updateUseCase).updateBalances(LocalDate.of(2026, 11, 30));
    }

    @Test
    void postDefaultsMissingDateToClock() throws Exception {
        mockMvc.perform(post("/api/v1/time-deposits/update-balances"))
                .andExpect(status().isNoContent());

        verify(updateUseCase).updateBalances(LocalDate.of(2026, 12, 8));
    }
}
