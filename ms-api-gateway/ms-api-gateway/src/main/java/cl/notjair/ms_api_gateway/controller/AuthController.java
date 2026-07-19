package cl.notjair.ms_api_gateway.controller;


import cl.notjair.ms_api_gateway.service.JwtService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtService jwtService;

    // Usuarios de prueba
    private static final Map<String, String> USERS = new HashMap<>();

    static {
        USERS.put("admin", "admin123");
        USERS.put("user", "user123");
        USERS.put("petsitter", "petsitter2024");
    }

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<?>> login(@RequestBody LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        if (USERS.containsKey(username) && USERS.get(username).equals(password)) {
            String token = jwtService.generateToken(username);

            AuthResponse response = new AuthResponse(
                    token,
                    username,
                    "Login exitoso"
            );

            return Mono.just(ResponseEntity.ok(response));
        }

        Map<String, String> error = Map.of("error", "Credenciales inválidas");
        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error));
    }

    @GetMapping("/validate")
    public Mono<ResponseEntity<?>> validateToken(@RequestHeader("Authorization") String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            if (jwtService.validateToken(token)) {
                String username = jwtService.extractUsername(token);
                Map<String, Object> response = Map.of(
                        "valid", true,
                        "username", username
                );
                return Mono.just(ResponseEntity.ok(response));
            }
        }

        Map<String, Object> error = Map.of("valid", false, "error", "Token inválido");
        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error));
    }

    // DTOs internos
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginRequest {
        private String username;
        private String password;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuthResponse {
        private String token;
        private String username;
        private String message;
    }
}
