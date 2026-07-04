package com.dojo.system.config;

import com.dojo.system.security.JwtFiltro;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SeguridadConfig {

    private final JwtFiltro jwtFiltro;

    public SeguridadConfig(@Lazy JwtFiltro jwtFiltro) {
        this.jwtFiltro = jwtFiltro;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**", "/", "/*.html",
                    "/css/**", "/js/**", "/img/**", "/favicon.ico").permitAll()
                .requestMatchers("/api/usuarios", "/api/usuarios/**").hasAnyRole("DIRECTOR")
                .requestMatchers(HttpMethod.POST, "/api/estudiantes", "/api/estudiantes/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers(HttpMethod.PUT, "/api/estudiantes", "/api/estudiantes/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers(HttpMethod.PATCH, "/api/estudiantes", "/api/estudiantes/**").hasAnyRole("DIRECTOR", "SECRETARIA", "INSTRUCTOR", "ESTUDIANTE")
                .requestMatchers(HttpMethod.DELETE, "/api/estudiantes", "/api/estudiantes/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.GET, "/api/estudiantes", "/api/estudiantes/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
                .requestMatchers("/api/asistencias", "/api/asistencias/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
                .requestMatchers("/api/pagos", "/api/pagos/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers("/api/reportes", "/api/reportes/**").hasAnyRole("DIRECTOR", "SECRETARIA", "INSTRUCTOR")
                .requestMatchers(HttpMethod.GET, "/api/sedes", "/api/sedes/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
                .requestMatchers(HttpMethod.POST, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.PUT, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.DELETE, "/api/sedes", "/api/sedes/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.GET, "/api/horarios", "/api/horarios/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
                .requestMatchers(HttpMethod.GET, "/api/cinturones", "/api/cinturones/**").hasAnyRole("DIRECTOR", "INSTRUCTOR", "SECRETARIA", "ESTUDIANTE")
                .requestMatchers(HttpMethod.POST, "/api/cinturones", "/api/cinturones/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.PUT, "/api/cinturones", "/api/cinturones/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.DELETE, "/api/cinturones", "/api/cinturones/**").hasRole("DIRECTOR")
                .requestMatchers(HttpMethod.POST, "/api/productos", "/api/productos/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers(HttpMethod.PUT, "/api/productos", "/api/productos/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers(HttpMethod.DELETE, "/api/productos", "/api/productos/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers(HttpMethod.GET, "/api/productos", "/api/productos/**").hasAnyRole("DIRECTOR", "SECRETARIA", "INSTRUCTOR", "ESTUDIANTE")
                .requestMatchers("/api/ventas", "/api/ventas/**").hasAnyRole("DIRECTOR", "SECRETARIA")
                .requestMatchers("/api/perfil", "/api/perfil/**").authenticated()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFiltro, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
