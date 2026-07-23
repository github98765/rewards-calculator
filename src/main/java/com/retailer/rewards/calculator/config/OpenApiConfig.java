package com.retailer.rewards.calculator.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rewardCalculatorApiDocumentation() {
        return new OpenAPI()
                .info(new Info()
                        .title("Reward Points Calculator API")
                        .version("1.0.0")
                        .description("REST API to calculate customer reward points based on transaction history."));
    }

}
