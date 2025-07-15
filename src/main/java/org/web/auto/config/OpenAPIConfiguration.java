package org.web.auto.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI 3.0 Configuration for Financial Accounts API
 * Configures Swagger/SpringDoc documentation for the application
 */
@Configuration
public class OpenAPIConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("💰 Financial Accounts Management API")
                        .version("1.0.0")
                        .description("""
                                Spring Boot REST API for managing financial accounts and transactions.
                                
                                Features:
                                - Account Management (CRUD operations)
                                - Transaction Tracking
                                - H2 In-Memory Database
                                - CSV Data Import/Export
                                - Spring Security integration
                                """)
                        .contact(new Contact()
                                .name("Financial Accounts Team")
                                .url("http://localhost:8080")
                                .email("support@financial-accounts.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server"),
                        new Server()
                                .url("https://localhost:8443")
                                .description("Development Server (HTTPS)")));
    }
}
