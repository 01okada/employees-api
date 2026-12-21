package com.github._okada.employees.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){

        UserDetails matheus = User.builder()
                .username("Matheus")
                .password("{noop}okada")
                .roles("EMPLOYEE")
                .build();

        UserDetails mariana = User.builder()
                .username("mariana")
                .password("{noop}okada")
                .roles("EMPLOYEE","MANAGER")
                .build();

        UserDetails marina = User.builder()
                .username("marina")
                .password("{noop}okada")
                .roles("EMPLOYEE", "MANAGER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(matheus,mariana, marina);

    }

}
