package cl.app.ms_pets_bs.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PetSitter - API de Mascotas (Business Service)")
                        .version("1.0.0")
                        .description("API de lógica de negocio para la gestión de mascotas en PetSitter. " +
                                "Este microservicio valida reglas de negocio antes de persistir datos.")
                        .contact(new Contact()
                                .name("Equipo PetSitter")
                                .email("soporte@petsitter.cl")
                                .url("https://petsitter.cl"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Servidor de desarrollo - Business Service"),
                        new Server()
                                .url("http://localhost:8082")
                                .description("Servidor de desarrollo - Data Service")
                ));
    }
}