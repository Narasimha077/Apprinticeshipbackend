package com.cts.springboot.security;

import com.cts.springboot.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService userDetailsService;
    private final JwtAuthEntryPoint authEntryPoint;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                          CustomUserDetailsService userDetailsService,
                          JwtAuthEntryPoint authEntryPoint) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
        this.authEntryPoint = authEntryPoint;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .exceptionHandling(ex -> ex.authenticationEntryPoint(authEntryPoint))
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                // Public — auth endpoints and Swagger UI
                .requestMatchers(
                        "/api/auth/login",
                        "/api/auth/register",
                        "/api/auth/forgot-password",
                        "/api/auth/reset-password",
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs/**"
                ).permitAll()

                // Admin only
                .requestMatchers("/api/users/**").hasRole("ADMIN")
                .requestMatchers("/api/audit-logs/**").hasRole("ADMIN")
                .requestMatchers("/api/trade-courses/**").hasRole("ADMIN")
                .requestMatchers("/api/competency-units/**").hasRole("ADMIN")
                .requestMatchers("/api/training-batches/**").hasRole("ADMIN")

                // Trainees may READ their own placement / attendance / stipend / results
                .requestMatchers(HttpMethod.GET, "/api/placements/**").hasAnyRole("ADMIN", "PLACEMENT_OFFICER", "TRAINEE")
                .requestMatchers(HttpMethod.GET, "/api/attendance-summaries/**").hasAnyRole("ADMIN", "STIPEND_ADMIN", "TRAINEE")
                .requestMatchers(HttpMethod.GET, "/api/stipend-disbursements/**").hasAnyRole("ADMIN", "STIPEND_ADMIN", "TRAINEE")
                .requestMatchers(HttpMethod.GET, "/api/competency-results/**").hasAnyRole("ADMIN", "ASSESSOR", "TRAINEE")

                // Placement Officer
                .requestMatchers("/api/placements/**").hasAnyRole("ADMIN", "PLACEMENT_OFFICER")
                .requestMatchers("/api/vacancies/**").hasAnyRole("ADMIN", "PLACEMENT_OFFICER", "EMPLOYER")
                .requestMatchers("/api/employers/**").hasAnyRole("ADMIN", "PLACEMENT_OFFICER")

                // OJT confirm/reject (specific actions before the wildcard)
                .requestMatchers("/api/ojt-logs/*/confirm").hasAnyRole("EMPLOYER", "ADMIN")
                .requestMatchers("/api/ojt-logs/*/reject").hasAnyRole("EMPLOYER", "ADMIN")

                // Trainee
                .requestMatchers("/api/enrollments/**").hasAnyRole("ADMIN", "TRAINEE")
                .requestMatchers("/api/ojt-logs/**").hasAnyRole("ADMIN", "TRAINEE", "EMPLOYER")
                .requestMatchers("/api/certificates/**").hasAnyRole("ADMIN", "TRAINEE", "ASSESSOR")

                // Assessor
                .requestMatchers("/api/trade-tests/**").hasAnyRole("ADMIN", "ASSESSOR")
                .requestMatchers("/api/competency-results/**").hasAnyRole("ADMIN", "ASSESSOR")
                .requestMatchers("/api/test-results/**").hasAnyRole("ADMIN", "ASSESSOR")

                // Stipend Admin
                .requestMatchers("/api/attendance-summaries/**").hasAnyRole("ADMIN", "STIPEND_ADMIN")
                .requestMatchers("/api/stipend-disbursements/**").hasAnyRole("ADMIN", "STIPEND_ADMIN")

                // Notifications
                .requestMatchers("/api/notifications/**").authenticated()

                .anyRequest().authenticated()
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setExposedHeaders(List.of("Authorization"));
        config.setAllowCredentials(false);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
