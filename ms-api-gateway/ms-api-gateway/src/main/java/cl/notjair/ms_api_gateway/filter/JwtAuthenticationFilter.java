package cl.notjair.ms_api_gateway.filter;

import cl.notjair.ms_api_gateway.service.JwtService;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GatewayFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        // Extraer el token directamente
        String token = extractToken(request);

        // Si no hay token, rechazar
        if (token == null) {
            return onError(exchange, "Token de autorización faltante", HttpStatus.UNAUTHORIZED);
        }

        // Validar token
        if (!jwtService.validateToken(token)) {
            return onError(exchange, "Token inválido o expirado", HttpStatus.UNAUTHORIZED);
        }

        // Token válido, continuar con la petición
        return chain.filter(exchange);
    }

    private String extractToken(ServerHttpRequest request) {
        // Obtener el header Authorization
        String authHeader = request.getHeaders().getFirst("Authorization");

        // Verificar que existe y empieza con "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }

        return null;
    }

    private Mono<Void> onError(ServerWebExchange exchange, String message, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        return response.setComplete();
    }
}