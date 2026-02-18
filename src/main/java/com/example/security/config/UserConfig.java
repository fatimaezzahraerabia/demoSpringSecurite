package com.example.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails superAdmin = User.builder()
                .username("superadmin")
                .password(passwordEncoder().encode("password"))
                .roles("SUPER_ADMIN", "ADMIN", "PROF", "ETUDIANT")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("password"))
                .roles("ADMIN", "PROF", "ETUDIANT")
                .build();

        UserDetails prof = User.builder()
                .username("prof")
                .password(passwordEncoder().encode("password"))
                .roles("PROF", "ETUDIANT")
                .build();

        UserDetails etudiant = User.builder()
                .username("etudiant")
                .password(passwordEncoder().encode("password"))
                .roles("ETUDIANT")
                .build();

        return new InMemoryUserDetailsManager(superAdmin, admin, prof, etudiant);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
