package com.ecommerce.boronvino_api.service;

import com.ecommerce.boronvino_api.dto.request.LoginRequest;
import com.ecommerce.boronvino_api.dto.request.RegistroRequest;
import com.ecommerce.boronvino_api.exception.CredencialesInvalidasException;
import com.ecommerce.boronvino_api.exception.RecursoNoEncontradoException;
import com.ecommerce.boronvino_api.exception.ReglaDeNegocioException;
import com.ecommerce.boronvino_api.model.Permisos;
import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.repository.ClienteRepository;
import org.springframework.security.core.token.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public Cliente registrar(RegistroRequest request) {
        if (clienteRepository.existsByCorreoElectronico(request.correoElectronico())) {
            throw new ReglaDeNegocioException("Ya existe una cuenta con el correo electrónico " + request.correoElectronico());
        }
        Cliente cliente = new Cliente();
        cliente.setNombre(request.nombre());
        cliente.setCorreoElectronico(request.correoElectronico());
        cliente.setContrasena(passwordEncoder.encode(request.contrasena()));
        cliente.setPermisos(Permisos.CLIENTE);
        return clienteRepository.save(cliente);
    }

    public String login(LoginRequest request) {
        Cliente cliente = clienteRepository.existsByCorreoElectronico(request.correoElectronico())
                .orElseThrow(() -> new CredencialesInvalidasException());
        if (!passwordEncoder.matches(request.contrasena(), cliente.getContrasena())) {
            throw new CredencialesInvalidasException();
        }
        return tokenService.generar(cliente);
    }

    public Cliente buscarPorCorreoElectronico(String correoelectronico) {
        return clienteRepository.findByCorreoElectronico(correoelectronico)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe una cuenta con el correo electronico " + correoelectronico));
    }
}