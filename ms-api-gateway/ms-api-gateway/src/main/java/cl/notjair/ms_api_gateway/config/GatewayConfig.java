package cl.notjair.ms_api_gateway.config;

import cl.notjair.ms_api_gateway.filter.JwtAuthenticationFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public GatewayConfig(JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Ruta de autenticación (SIN JWT)
                .route("auth-route", r -> r
                        .path("/api/auth/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("http://localhost:8000"))

                // Ruta de mascotas (CON JWT)
                .route("mascotas-route", r -> r
                        .path("/api/mascotas/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .filter(jwtFilter))
                        .uri("http://localhost:8080"))

                .build();
    }
}


