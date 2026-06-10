package org.example.dronelog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DroneLog registra operações de mapeamento, inspeção e monitoramento com drones. ")
                        .version("1.0")
                        .description("DroneLog a empresa que atravez de proficionais bem qualificados realiza o mapeamento," +
                                "inspeção eo monitoramento com drones."));
    }
}
