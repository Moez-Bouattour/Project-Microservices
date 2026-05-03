package com.example.patient_service;

import com.example.patient_service.Security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**","/actuator/**","/patients/add").permitAll()
                .requestMatchers("/patients").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/patients/search").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/patients/{id}").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/patients/*/full").hasAnyAuthority("ROLE_ADMIN","ROLE_PATIENT","ROLE_DOCTOR")
                .anyRequest().authenticated()
        );

        http.addFilterBefore(new JwtFilter(),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
