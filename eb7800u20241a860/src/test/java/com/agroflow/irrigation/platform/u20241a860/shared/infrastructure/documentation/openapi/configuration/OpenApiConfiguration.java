package com.agroflow.irrigation.platform.u20241a860.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** OpenAPI configuration without security. */
@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI agroFlowOpenApi() {
        return new OpenAPI().info(new Info().title("Netafim - AgroFlow Platform")
                .description("API para consultar estaciones de abastecimiento y registrar órdenes de suministro de agua para riego.")
                .version("1.0.0"));
    }
}
