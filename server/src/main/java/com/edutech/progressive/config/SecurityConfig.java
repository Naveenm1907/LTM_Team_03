package com.edutech.progressive.config;

import com.edutech.progressive.jwt.JwtRequestFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    private final UserDetailsService userDetailsService;
    private final JwtRequestFilter jwtRequestFilter;
    private final PasswordEncoder passwordEncoder;

    public SecurityConfig(
            UserDetailsService userDetailsService,
            JwtRequestFilter jwtRequestFilter,
            PasswordEncoder passwordEncoder) {

        this.userDetailsService = userDetailsService;
        this.jwtRequestFilter = jwtRequestFilter;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth)
            throws Exception {

        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
    }

    @Override
    protected void configure(HttpSecurity http)
            throws Exception {

        http
            .cors()
            .and()
            .csrf().disable()

            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)

            .and()
            .authorizeRequests()

                // Public login and registration
                .antMatchers("/auth/**").permitAll()

                // Admin operations
                .antMatchers(
                        HttpMethod.POST,
                        "/customers"
                ).hasAuthority("ADMIN")

                .antMatchers(
                        HttpMethod.DELETE,
                        "/customers/**"
                ).hasAuthority("ADMIN")

                .antMatchers(
                        HttpMethod.POST,
                        "/accounts"
                ).hasAuthority("ADMIN")

                .antMatchers(
                        HttpMethod.DELETE,
                        "/accounts/**"
                ).hasAuthority("ADMIN")

                // User and admin operations
                .antMatchers(
                        HttpMethod.GET,
                        "/accounts/**"
                ).hasAnyAuthority("USER", "ADMIN")

                .antMatchers(
                        "/transactions/**"
                ).hasAnyAuthority("USER", "ADMIN")

                // Remaining endpoints require authentication
                .anyRequest().authenticated()

            .and()
            .addFilterBefore(
                    jwtRequestFilter,
                    UsernamePasswordAuthenticationFilter.class);
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean()
            throws Exception {

        return super.authenticationManagerBean();
    }
}