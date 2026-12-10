package com.ecommerce.boronvino_api.config;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
public class SecurityConfig {

    private final SecretKey llave;

    public SecurityConfig(@Value("${jwt.secreto}") String secreto) {
        this.llave = new SecretKeySpec(
                secreto.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256"
        );
    }

    // CONVERSOR DE ROLES JWT
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter autoridades =
                new JwtGrantedAuthoritiesConverter();

        autoridades.setAuthoritiesClaimName("permisos");
        autoridades.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter convertidor =
                new JwtAuthenticationConverter();

        convertidor.setJwtGrantedAuthoritiesConverter(autoridades);

        return convertidor;
    }

    // CONFIGURACIÓN DE SEGURIDAD
    @Bean
    public SecurityFilterChain filtros(
            HttpSecurity http,
            JwtAuthenticationConverter jwtAuthenticationConverter,
            CorsConfigurationSource corsConfigurationSource   // <- agregar
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))   // <- sin el null
                .sessionManagement(sesion ->
                        sesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                
                .authorizeHttpRequests(reglas -> reglas

                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()

                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // AUTENTICACIÓN
                        .requestMatchers("/api/auth/**").permitAll()

                        // CATÁLOGO PÚBLICO
                        .requestMatchers(HttpMethod.GET, "/api/productos/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/proveedor/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categorias/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categoria/**").permitAll()

                        // PRODUCTOS - ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/productos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/productos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/productos/**").hasRole("ADMIN")

                        // PROVEEDORES - ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/proveedor/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/proveedor/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/proveedor/**").hasRole("ADMIN")

                        // CATEGORÍAS - ADMIN
                        .requestMatchers(HttpMethod.POST, "/api/categorias/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/categorias/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/categorias/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/categoria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/categoria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/categoria/**").hasRole("ADMIN")

                        // CARRITO - CLIENTE
                        .requestMatchers("/api/carrito/**").hasRole("CLIENTE")
                        .requestMatchers("/api/detalles-carrito/**").hasRole("CLIENTE")

                        // FACTURAS
                        .requestMatchers(HttpMethod.POST, "/api/facturas/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/facturas/**")
                        .hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/facturas/**").hasRole("ADMIN")

                        // CLIENTES - ADMIN
                        .requestMatchers("/api/clientes/**").hasRole("ADMIN")

                        // FORMAS DE PAGO
                        .requestMatchers("/api/formapago/**").authenticated()

                        // CUALQUIER OTRA RUTA REQUIERE AUTENTICACIÓN
                        .anyRequest().authenticated()
                )

                .oauth2ResourceServer(oauth2 -> oauth2

                        .jwt(jwt -> jwt.jwtAuthenticationConverter(
                                jwtAuthenticationConverter
                        ))

                        .authenticationEntryPoint((request, response, ex) -> {
                            response.setHeader("WWW-Authenticate", "Bearer");

                            responder(
                                    response,
                                    HttpServletResponse.SC_UNAUTHORIZED,
                                    "Necesitas iniciar sesión con un token válido"
                            );
                        })

                        .accessDeniedHandler((request, response, ex) ->
                                responder(
                                        response,
                                        HttpServletResponse.SC_FORBIDDEN,
                                        "Tu rol no tiene permiso para hacer esto"
                                )
                        )
                );

        return http.build();
    }

    // JWT ENCODER / DECODER
    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(llave).build();
    }

    @Bean
    public JwtEncoder jwtEncoder() {
        return NimbusJwtEncoder.withSecretKey(llave).build();
    }

    // PASSWORD ENCODER
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // CORS
    @Bean
    public CorsConfigurationSource corsConfigurationSource(
            @Value("${cors.origenes}") List<String> origenes
    ) {

        CorsConfiguration permisos = new CorsConfiguration();

        permisos.setAllowedOrigins(origenes);

        permisos.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );

        permisos.setAllowedHeaders(
                List.of("Authorization", "Content-Type", "Accept")
        );

        permisos.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource fuente =
                new UrlBasedCorsConfigurationSource();

        fuente.registerCorsConfiguration("/api/**", permisos);

        return fuente;
    }

    // RESPUESTA DE ERRORES
    private void responder(
            HttpServletResponse response,
            int status,
            String mensaje
    ) throws IOException {

        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");

        response.getWriter().write(
                "{\"status\":" + status +
                        ",\"mensaje\":\"" + mensaje +
                        "\",\"campos\":{}}"
        );
    }
}