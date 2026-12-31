package com.ecomapp.ecomapp.config;


import com.ecomapp.ecomapp.filter.JwtAuthFilter;
import com.ecomapp.ecomapp.services.UserDetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SpringSecurityConfig{

    @Autowired
    private UserDetailServiceImpl userDetailService;

    @Autowired
    private JwtAuthFilter jwtAuthFilter;
    @Bean
    SecurityFilterChain appSecurity(HttpSecurity http) throws Exception{
         http.csrf(AbstractHttpConfigurer::disable).
                 httpBasic(AbstractHttpConfigurer::disable).
                 headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig:: sameOrigin)).
                 sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).
                 authenticationManager(authenticationManager()).
                authorizeHttpRequests(req -> req.requestMatchers("/public/health-check", "/login", "/signin", "/v3/api-docs/**", "/swagger-ui/**", "/h2-console/**", "/favicon.ico").permitAll().
                        anyRequest().authenticated());
         http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(daoAuthenticationProvider);
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
