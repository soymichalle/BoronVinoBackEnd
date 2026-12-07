package com.ecommerce.boronvino_api.config;

import com.ecommerce.boronvino_api.model.Cliente;
import com.ecommerce.boronvino_api.model.Permisos;
import com.ecommerce.boronvino_api.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatosIniciales {

    @Bean
    public CommandLineRunner crearPersonal(ClienteRepository clienteRepository,
                                           PasswordEncoder passwordEncoder,
                                           @Value("${semilla.admin.correo:}") String correoAdmin,
                                           @Value("${semilla.admin.contrasena:}") String contrasenaAdmin) {
        return args -> {
            if (correoAdmin != null && !correoAdmin.isBlank()
                    && contrasenaAdmin != null && !contrasenaAdmin.isBlank()) {
                crearSiNoExiste(
                        clienteRepository,
                        passwordEncoder,
                        "Administrador BoronVino",
                        correoAdmin,
                        contrasenaAdmin,
                        Permisos.ADMIN
                );
            }
        };
    }

    private void crearSiNoExiste(ClienteRepository clienteRepository,
                                 PasswordEncoder passwordEncoder,
                                 String nombre,
                                 String correoElectronico,
                                 String contrasena,
                                 Permisos permisos) {
        if (clienteRepository.existsByCorreoElectronico(correoElectronico)) {
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setCorreoElectronico(correoElectronico);
        cliente.setContrasena(passwordEncoder.encode(contrasena));
        cliente.setPermisos(permisos);

        clienteRepository.save(cliente);
    }
}
