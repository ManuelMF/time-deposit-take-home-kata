package org.ikigaidigital.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.ikigaidigital.application.port.inbound.GetTimeDepositsUseCase;
import org.ikigaidigital.application.port.inbound.UpdateBalancesUseCase;
import org.ikigaidigital.infrastructure.web.dto.TimeDepositResponse;
import org.ikigaidigital.infrastructure.web.mapper.TimeDepositWebMapper;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/time-deposits")
@Tag(name = "Time Deposits")
public class TimeDepositController {
    private final GetTimeDepositsUseCase getTimeDepositsUseCase;
    private final UpdateBalancesUseCase updateBalancesUseCase;
    private final Clock clock;

    public TimeDepositController(GetTimeDepositsUseCase getTimeDepositsUseCase,
                                 UpdateBalancesUseCase updateBalancesUseCase,
                                 Clock clock) {
        this.getTimeDepositsUseCase = getTimeDepositsUseCase;
        this.updateBalancesUseCase = updateBalancesUseCase;
        this.clock = clock;
    }

    @GetMapping
    @Operation(summary = "Retrieve all time deposits with withdrawals")
    @ApiResponse(responseCode = "200", description = "Time deposits returned successfully")
    public List<TimeDepositResponse> getTimeDeposits() {
        return getTimeDepositsUseCase.getAllTimeDeposits().stream()
                .map(TimeDepositWebMapper::toResponse)
                .toList();
    }

    @PostMapping("/update-balances")
    @Operation(summary = "Update balances for all time deposits")
    @ApiResponse(responseCode = "204", description = "Balances updated successfully")
    public ResponseEntity<Void> updateBalances(
            @Parameter(description = "As-of date in ISO-8601 YYYY-MM-DD format")
            @RequestParam(name = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        LocalDate asOfDate = date == null ? LocalDate.now(clock) : date;
        updateBalancesUseCase.updateBalances(asOfDate);
        return ResponseEntity.noContent().build();
    }
}
