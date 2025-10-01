package com.example.SpringMVC_Security.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;


@Configuration
public class UserConfiguration {

    //Luu y : Khi set up users va authorities thi phai them 's' . neu khong JDBC se~ khong hieu va khong nhan duoc du lieu

    @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(
                configure -> configure
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/manager/**").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/user/**").hasAnyRole("ADMIN", "MANAGER", "TEACHER")
                        .requestMatchers("/public").permitAll()
                        .anyRequest().permitAll()
        ).formLogin(
            form ->form.loginPage("/showLoginPage").loginProcessingUrl("/authenticateTheUser").permitAll()
        ).logout(
                logout ->logout.permitAll()
        ).exceptionHandling(
                configure -> configure.accessDeniedPage("/showPage403")
        );
        return httpSecurity.build();
    }

}
