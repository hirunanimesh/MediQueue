package com.mediQueue.mediQueue_backend.config;

import com.mediQueue.mediQueue_backend.filter.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception {
        http
                // Disable CSRF (not needed for stateless JWT)
                .csrf(AbstractHttpConfigurer::disable)

                // Configure endpoint authorization
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/api/v1/auth/register/patient",
                                "/api/v1/auth/register",
                                "/api/v1/auth/register/doctor",
                                "/api/v1/auth/login",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html").permitAll()

                        // Doctor-only receptionist registration
                        .requestMatchers("/api/v1/auth/register/recep").hasAuthority("ROLE_DOCTOR")

                        // Medical center creation restricted to doctors
                        .requestMatchers("/api/v1/medical-center/create").hasAuthority("ROLE_DOCTOR")

                        // Medical center endpoints: doctors and patients can access other routes
                        .requestMatchers("/api/v1/medical-center/update").hasAnyAuthority("ROLE_DOCTOR")
                        .requestMatchers("/api/v1/medical-center/owned-medical-centers").hasAnyAuthority("ROLE_DOCTOR")
                        .requestMatchers("/api/v1/medical-center/**").hasAnyAuthority("ROLE_DOCTOR","ROLE_PATIENT")
                        .requestMatchers("/api/v1/session-template/**").hasAuthority("ROLE_DOCTOR")
                        .requestMatchers("/api/v1/notifications/**").authenticated()


                        // Role-based endpoints
                        .requestMatchers("/api/v1/patient/**").hasAuthority("ROLE_PATIENT")
                        .requestMatchers("/api/v1/admin/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers("/api/v1/receptionist/**").hasAuthority("ROLE_RECEPTIONIST")
                        .requestMatchers("/api/v1/doctor/**").hasAuthority("ROLE_DOCTOR")

                        //session based enpoints
                        .requestMatchers("/api/v1/session/**").hasAnyAuthority("ROLE_DOCTOR", "ROLE_RECEPTIONIST", "ROLE_PATIENT","ROLE_ADMIN")


                        // All other endpoints require authentication
                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
