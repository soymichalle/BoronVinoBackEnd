package com.ecommerce.boronvino_api.config;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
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

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
public class SecurityConfig {
    private final SecretKey llave;

    public SecurityConfig(@Value("${jwt.secreto}") String secreto) {
        this.llave = new SecretKeySpec(secreto.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    }

    @Bean
    public SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                // No necesitamos protección CSRF porque usamos JWT sin sesiones.
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sesion -> sesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(reglas -> reglas
                        // Puertas abiertas: Swagger, cuentas y la cartelera
                        .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        // Manejo de errores
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        // Solicitudes CORS
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // Autenticación: login y registro
                        .requestMatchers("/api/auth/**").permitAll()
                        // =====================================
                        // CATÁLOGO PÚBLICO
                        // =====================================
                        .requestMatchers(HttpMethod.GET, "/api/productos/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/proveedor/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categorias/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categoria/**").permitAll()
                        // =====================================
                        // GESTIÓN DE PRODUCTOS - ADMIN
                        // =====================================
                        .requestMatchers(HttpMethod.POST, "/api/productos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/productos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/productos/**").hasRole("ADMIN")
                        // =====================================
                        // GESTIÓN DE PROVEEDORES - ADMIN
                        // =====================================
                        .requestMatchers(HttpMethod.POST, "/api/proveedor/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/proveedor/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/proveedor/**").hasRole("ADMIN")
                        // =====================================
                        // GESTIÓN DE CATEGORÍAS - ADMIN
                        // =====================================
                        .requestMatchers(HttpMethod.POST, "/api/categorias/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/categorias/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/categorias/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/categoria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/categoria/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/categoria/**").hasRole("ADMIN")
                        // =====================================
                        // CARRITO - CLIENTE
                        // =====================================
                        .requestMatchers("/api/carrito/**")
                        .hasRole("CLIENTE")
                        .requestMatchers("/api/detalles-carrito/**")
                        .hasRole("CLIENTE")
                        // =====================================
                        // FACTURAS / COMPRAS
                        // =====================================
                        .requestMatchers(HttpMethod.POST, "/api/facturas/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/facturas/**").hasAnyRole("CLIENTE", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/facturas/**").hasRole("ADMIN")
                        // =====================================
                        // CLIENTES
                        // =====================================
                        .requestMatchers("/api/clientes/**")
                        .hasRole("ADMIN")
                        // =====================================
                        // FORMAS DE PAGO
                        // =====================================
                        .requestMatchers("/api/formapago/**")
                        .authenticated()
                        // Todo lo demás (por ejemplo /api/usuarios/yo): basta con tener un token válido
                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(convertidorDeRoles()))
                        // 401: no sé quién eres (sin token, token vencido o alterado)
                        .authenticationEntryPoint((request, response, ex) -> {
                            response.setHeader("WWW-Authenticate", "Bearer");
                            responder(response, HttpServletResponse.SC_UNAUTHORIZED,
                                    "Necesitas iniciar sesión con un token válido");
                        })
                        // 403: sé quién eres, pero tu rol no te deja entrar
                        .accessDeniedHandler((request, response, ex) ->
                                responder(response, HttpServletResponse.SC_FORBIDDEN,
                                        "Tu rol no tiene permiso para hacer esto")));
        return http.build();
    }

    // Lee el claim "rol" del token y lo vuelve ROLE_<rol>, que es lo que busca hasRole(...)
    private JwtAuthenticationConverter convertidorDeRoles() {
        JwtGrantedAuthoritiesConverter autoridades = new JwtGrantedAuthoritiesConverter();
        autoridades.setAuthoritiesClaimName("permisos");
        autoridades.setAuthorityPrefix("ROLE_");
        JwtAuthenticationConverter convertidor = new JwtAuthenticationConverter();
        convertidor.setJwtGrantedAuthoritiesConverter(autoridades);
        return convertidor;
    }

    // Misma forma que ErrorResponse, para que todos los errores se vean igual
    private void responder(HttpServletResponse response, int status, String mensaje) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"status\":" + status + ",\"mensaje\":\"" + mensaje + "\",\"campos\":{}}");
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(llave).build();
    }

    @Bean
    public JwtEncoder jwtEncoder() {
        return NimbusJwtEncoder.withSecretKey(llave).build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(@Value("${cors.origenes}") List<String> origenes) {
        CorsConfiguration permisos = new CorsConfiguration();
        permisos.setAllowedOrigins(origenes);
        permisos.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        permisos.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept"));
        UrlBasedCorsConfigurationSource fuente = new UrlBasedCorsConfigurationSource();
        fuente.registerCorsConfiguration("/api/**", permisos);
        return fuente;
    }
}