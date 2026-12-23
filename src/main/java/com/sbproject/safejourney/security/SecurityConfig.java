package com.sbproject.safejourney.security;

import jakarta.servlet.DispatcherType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())
        .cors(cors -> {})

        .authorizeHttpRequests(auth -> auth

            // Allow internal JSP page forwarding
            .dispatcherTypeMatchers(
                DispatcherType.FORWARD,
                DispatcherType.INCLUDE
            ).permitAll()

            // Allow public pages and resources
            .requestMatchers(
                "/", "/login", "/register",
                "/dashboard", "/track/**",
                "/css/**", "/js/**", "/favicon.ico",
                "/api/auth/**",
                "/swagger-ui/**", "/swagger-ui.html",
                "/v3/api-docs/**", "/public/**"
            ).permitAll()

            // Other requests require authentication
            .anyRequest().authenticated()
        )

        .addFilterBefore(
            jwtFilter,
            UsernamePasswordAuthenticationFilter.class
        );

    return http.build();
}

}
