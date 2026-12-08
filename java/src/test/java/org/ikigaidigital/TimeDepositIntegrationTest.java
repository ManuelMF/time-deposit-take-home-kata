package org.ikigaidigital;

import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.application.port.outbound.WithdrawalRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.model.Withdrawal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers(disabledWithoutDocker = true)
class TimeDepositIntegrationTest {

    @Container
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine")
            .withDatabaseName("time_deposit_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TimeDepositRepository timeDepositRepository;

    @Autowired
    private WithdrawalRepository withdrawalRepository;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void flywayCreatesTablesAndSeedData() {
        Integer depositCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM \"timeDeposits\"", Integer.class);
        Integer withdrawalCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM \"withdrawals\"", Integer.class);
        Integer appliedMigrationCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM flyway_schema_history WHERE success = true", Integer.class);

        assertEquals(5, depositCount);
        assertEquals(4, withdrawalCount);
        assertEquals(1, appliedMigrationCount);

        BigDecimal balance = jdbcTemplate.queryForObject(
                "SELECT \"balance\" FROM \"timeDeposits\" WHERE \"id\" = 1", BigDecimal.class);
        String planType = jdbcTemplate.queryForObject(
                "SELECT \"planType\" FROM \"timeDeposits\" WHERE \"id\" = 1", String.class);
        BigDecimal withdrawalAmount = jdbcTemplate.queryForObject(
                "SELECT \"amount\" FROM \"withdrawals\" WHERE \"id\" = 1", BigDecimal.class);

        assertEquals(BigDecimal.valueOf(1000.00).setScale(2), balance);
        assertEquals("basic", planType);
        assertEquals(BigDecimal.valueOf(150.00).setScale(2), withdrawalAmount);
    }

    @Test
    void databaseEnforcesRequiredAndForeignKeyConstraints() {
        assertThrows(DataIntegrityViolationException.class, () -> jdbcTemplate.update(
                "INSERT INTO \"timeDeposits\" (\"planType\", \"openedDate\", \"balance\") "
                        + "VALUES (NULL, '2026-01-01', 100.00)"));

        assertThrows(DataIntegrityViolationException.class, () -> jdbcTemplate.update(
                "INSERT INTO \"withdrawals\" (\"timeDepositId\", \"amount\", \"date\") "
                        + "VALUES (999999, 25.00, '2026-01-01')"));
    }

    @Test
    void repositoriesReadAndSaveSeedDataAndWithdrawals() {
        List<TimeDeposit> deposits = timeDepositRepository.findAll();
        List<Withdrawal> withdrawals = withdrawalRepository.findAll();

        assertEquals(5, deposits.size());
        assertEquals(4, withdrawals.size());

        List<Withdrawal> depositThreeWithdrawals =
                withdrawalRepository.findByTimeDepositId(3);
        assertEquals(2, depositThreeWithdrawals.size());

        TimeDeposit deposit = deposits.stream()
                .filter(candidate -> candidate.getId() == 4)
                .findFirst()
                .orElseThrow();
        deposit.setBalance(800.25);
        deposit.setLastInterestAppliedDate(LocalDate.of(2026, 12, 8));

        timeDepositRepository.saveAll(List.of(deposit));

        BigDecimal savedBalance = jdbcTemplate.queryForObject(
                "SELECT \"balance\" FROM \"timeDeposits\" WHERE \"id\" = 4", BigDecimal.class);
        LocalDate savedDate = jdbcTemplate.queryForObject(
                "SELECT \"lastInterestAppliedDate\" FROM \"timeDeposits\" WHERE \"id\" = 4", LocalDate.class);

        assertEquals(BigDecimal.valueOf(800.25).setScale(2), savedBalance);
        assertEquals(LocalDate.of(2026, 12, 8), savedDate);
    }

    @Test
    void getEndpointReturnsSeededDepositsAndWithdrawals() throws Exception {
        mockMvc.perform(get("/api/v1/time-deposits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].planType").value("basic"))
                .andExpect(jsonPath("$[0].balance").value(1000.00))
                .andExpect(jsonPath("$[0].withdrawals[0].amount").value(150.00));
    }

    @Test
    void postEndpointUpdatesBalancesWithExplicitDate() throws Exception {
        mockMvc.perform(post("/api/v1/time-deposits/update-balances")
                        .param("date", "2026-12-08"))
                .andExpect(status().isNoContent());

        TimeDeposit basic = timeDepositRepository.findAll().stream()
                .filter(deposit -> deposit.getId() == 1)
                .findFirst()
                .orElseThrow();

        assertEquals(BigDecimal.valueOf(1000.83).setScale(2),
                BigDecimal.valueOf(basic.getBalance()).setScale(2));
    }
}
