package org.ikigaidigital;

import org.ikigaidigital.domain.service.TimeDepositCalculator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Clock;

@SpringBootApplication
public class TimeDepositKataApplication {
    public static void main(String[] args) {
        SpringApplication.run(TimeDepositKataApplication.class, args);
    }

    @Bean
    public TimeDepositCalculator timeDepositCalculator() {
        return new TimeDepositCalculator();
    }

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
