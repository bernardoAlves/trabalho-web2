package com.example.colegio.infra;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final AuthenticationFilter authenticationFilter;

    public SecurityConfig(AuthenticationFilter authenticationFilter) {
        this.authenticationFilter = authenticationFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        return http
                .csrf(crsf -> crsf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {
                    auth
                            .requestMatchers("/error").permitAll()
                            .requestMatchers(HttpMethod.POST, "/login").permitAll()
                            .requestMatchers(HttpMethod.POST, "/usuario/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.GET, "/usuario/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.POST, "/aluno/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.PUT, "/aluno/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.DELETE, "/aluno/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.GET, "/aluno/**").hasAnyAuthority("ROLE_PROFESSOR", "ROLE_ALUNO")
                            .requestMatchers(HttpMethod.POST, "/disciplina/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.PUT, "/disciplina/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.DELETE, "/disciplina/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.GET, "/disciplina/**").hasAnyAuthority("ROLE_PROFESSOR", "ROLE_ALUNO")
                            .requestMatchers(HttpMethod.POST, "/turma/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.PUT, "/turma/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.DELETE, "/turma/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.PATCH, "/turma/**").hasAuthority("ROLE_PROFESSOR")
                            .requestMatchers(HttpMethod.GET, "/turma/**").hasAnyAuthority("ROLE_PROFESSOR", "ROLE_ALUNO")
                            .anyRequest().authenticated();
                })
                .addFilterBefore(this.authenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
