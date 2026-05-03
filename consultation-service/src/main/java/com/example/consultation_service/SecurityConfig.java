package com.example.consultation_service;

import com.example.consultation_service.Security.JwtFilter;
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
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**","/actuator/**","/doctors/add").permitAll()
                .requestMatchers("/doctors/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/consultations/**").hasAnyAuthority("ROLE_DOCTOR","ROLE_ADMIN")
                .requestMatchers("/appointments/patient").hasAnyAuthority("ROLE_ADMIN","ROLE_PATIENT","ROLE_DOCTOR")
                .requestMatchers("/appointments/search").hasAnyAuthority("ROLE_ADMIN","ROLE_PATIENT","ROLE_DOCTOR")
                .requestMatchers("/appointments/**").hasAnyAuthority("ROLE_DOCTOR","ROLE_ADMIN")
                .anyRequest().authenticated()
        );

        http.addFilterBefore(new JwtFilter(),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
