package com.skyllx.vehicle.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final HeaderAuthenticationFilter headerAuthenticationFilter;
    private final CustomAuthenticationEntryPoint authenticationEntryPoint;

    public SecurityConfig(HeaderAuthenticationFilter headerAuthenticationFilter, CustomAuthenticationEntryPoint authenticationEntryPoint) {
        this.headerAuthenticationFilter = headerAuthenticationFilter;
        this.authenticationEntryPoint = authenticationEntryPoint;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.disable())
                .exceptionHandling(ex -> ex.authenticationEntryPoint(authenticationEntryPoint))
                .sessionManagement(session -> session.sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.STATELESS))
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/**", "/error").permitAll()
                        .requestMatchers(HttpMethod.GET, "/vehicle/**").hasAnyRole("ADMIN", "SUPER_ADMIN", "DOCTOR", "RECEPTIONIST", "NURSE", "PHARMACIST", "LAB_TECHNICIAN", "HOD", "SECURITY_ADMIN")
                        .requestMatchers("/vehicle/**").hasAnyRole("ADMIN", "SUPER_ADMIN", "SECURITY_ADMIN", "HOD", "RECEPTIONIST")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(
                        headerAuthenticationFilter,
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
