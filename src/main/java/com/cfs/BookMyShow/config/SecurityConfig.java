package com.cfs.BookMyShow.config;

import com.cfs.BookMyShow.security.JwtAccessDeniedHandler;
import com.cfs.BookMyShow.security.JwtAuthEntryPoint;
import com.cfs.BookMyShow.security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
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
@RequiredArgsConstructor
public class SecurityConfig {

    
    private static final String[] ADMIN_MANAGED_PATHS = {
            "/api/movies/**", "/api/shows/**", "/api/cities/**",
            "/api/theaters/**", "/api/screen/**", "/api/seats/**"
    };

    private final JwtAuthFilter jwtAuthFilter;
    private final JwtAuthEntryPoint jwtAuthEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration configuration = new CorsConfiguration();

      
        configuration.setAllowedOriginPatterns(List.of("*"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));

        configuration.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
      
            .csrf(csrf -> csrf.disable())

            
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

    
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(jwtAuthEntryPoint)    
                    .accessDeniedHandler(jwtAccessDeniedHandler))   

            
            .authorizeHttpRequests(auth -> auth

         
                    .requestMatchers("/api/auth/me").authenticated()

                    .requestMatchers("/api/auth/**").permitAll()


                    .requestMatchers(
                            "/swagger-ui/**",
                            "/swagger-ui.html",
                            "/v3/api-docs/**",
                            "/swagger-resources/**").permitAll()

                    .requestMatchers(HttpMethod.GET,
                            "/api/movies/**",
                            "/api/shows/**",
                            "/api/cities/**",
                            "/api/theaters/**",
                            "/api/screen/**",
                            "/api/seats/**").permitAll()

                    
                    .requestMatchers(HttpMethod.GET, "/api/booking/show/*/available-seats").permitAll()


                    .requestMatchers(HttpMethod.POST,   ADMIN_MANAGED_PATHS).hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT,    ADMIN_MANAGED_PATHS).hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH,  ADMIN_MANAGED_PATHS).hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, ADMIN_MANAGED_PATHS).hasRole("ADMIN")

                    
                    .requestMatchers("/api/users/**").hasRole("ADMIN")

               
                    .anyRequest().authenticated()
            )

            
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
