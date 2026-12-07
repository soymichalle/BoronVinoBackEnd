package com.ecommerce.boronvino_api.controller;

import com.ecommerce.boronvino_api.dto.request.LoginRequest;
import com.ecommerce.boronvino_api.dto.request.RegistroRequest;
import com.ecommerce.boronvino_api.dto.response.TokenResponse;
import com.ecommerce.boronvino_api.dto.response.ClienteResponse;
import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.token.TokenService;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Cuentas", description = "Crear una cuenta e iniciar sesión")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registro")
    @Operation(summary = "Crea una cuenta de cliente")
    public ResponseEntity<ClienteResponse> registrar(@Valid @RequestBody RegistroRequest request) {
        Cliente creado = authService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ClienteResponse.desde(creado));
    }

    @PostMapping("/login")
    @Operation(summary = "Inicia sesión y devuelve un token")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(new TokenResponse(token));
    }
}
