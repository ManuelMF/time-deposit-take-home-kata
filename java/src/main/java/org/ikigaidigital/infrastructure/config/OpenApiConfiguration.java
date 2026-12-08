package org.ikigaidigital.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI timeDepositOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("XA Bank Time Deposit API")
                .description("Time deposit retrieval and balance update API")
                .version("1.0.0"));
    }
}
