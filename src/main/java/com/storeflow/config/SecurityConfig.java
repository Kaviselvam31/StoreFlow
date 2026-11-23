package com.storeflow.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.storeflow.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    // =========================
    // PASSWORD ENCODER
    // =========================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // =========================
    // AUTHENTICATION MANAGER
    // =========================
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    // =========================
    // SECURITY FILTER CHAIN
    // =========================
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth

                // -------------------------
                // PUBLIC FRONTEND FILES
                // -------------------------
                
        .requestMatchers(
        "/",
        "/index.html",
        "/login.html",
        "/*.html",
        "/css/**",
        "/js/**",
        "/image/**",
        "/favicon.ico"
            ).permitAll()
                // -------------------------
                // PUBLIC AUTH APIs
                // -------------------------
                .requestMatchers("/auth/**").permitAll()

                // -------------------------
                // USER REGISTRATION
                // -------------------------
                .requestMatchers("/users").permitAll()

                // -------------------------
                // ADMIN ONLY
                // -------------------------
                .requestMatchers("/users/**")
                .hasRole("ADMIN")

                // -------------------------
                // ADMIN + MANAGER
                // -------------------------
                .requestMatchers("/dashboard/**")
                .hasAnyRole("ADMIN", "MANAGER")

                // -------------------------
                // EVERYTHING ELSE
                // -------------------------
                .anyRequest().authenticated()
            )

            .addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}