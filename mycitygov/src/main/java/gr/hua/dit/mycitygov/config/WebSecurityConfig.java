
package gr.hua.dit.mycitygov.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.authorizeHttpRequests(auth -> auth

                // Pages anyone can visit
                .requestMatchers(
                        "/",
                        "/login",
                        "/css/**",
                        "/js/**",
                        "/actuator/health/**"
                ).permitAll()

                // Citizen pages
                .requestMatchers("/citizen/**")
                .hasRole("CITIZEN")

                // Employee pages
                .requestMatchers("/employee/**")
                .hasRole("EMPLOYEE")

                // Admin pages
                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                // Everything else requires login
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/dashboard", true)
                .failureUrl("/login?error")
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Temporary demo accounts.
    // Later we will replace these with PostgreSQL users.
    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder encoder,
            @Value("${DEMO_CITIZEN_PASSWORD}") String citizenPassword,
            @Value("${DEMO_EMPLOYEE_PASSWORD}") String employeePassword,
            @Value("${DEMO_ADMIN_PASSWORD}") String adminPassword) {

        var citizen = User.withUsername("maria@example.test")
                .password(encoder.encode(citizenPassword))
                .roles("CITIZEN")
                .build();

        var employee = User.withUsername("employee@example.test")
                .password(encoder.encode(employeePassword))
                .roles("EMPLOYEE")
                .build();

        var admin = User.withUsername("admin@example.test")
                .password(encoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(
                citizen,
                employee,
                admin
        );
    }
}
