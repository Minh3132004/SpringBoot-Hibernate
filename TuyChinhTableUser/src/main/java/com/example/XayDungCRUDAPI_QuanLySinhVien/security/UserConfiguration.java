package com.example.XayDungCRUDAPI_QuanLySinhVien.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;


@Configuration
public class UserConfiguration {

    //Luu y : Khi set up users va authorities thi phai them 's' . neu khong JDBC se~ khong hieu va khong nhan duoc du lieu

    @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
        jdbcUserDetailsManager.setUsersByUsernameQuery("select email, password, active from account where email=?");
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("select email, role from roles where email=?");
        return jdbcUserDetailsManager;
    }

    //Set phan quyen cho users
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        //        CACH 1

//        httpSecurity.authorizeHttpRequests(
//                configure -> configure
//                        .requestMatchers(HttpMethod.GET, "/api/students").hasAnyRole("teacher", "manager", "admin")
//                        .requestMatchers(HttpMethod.GET, "/api/students/**").hasAnyRole("teacher", "manager", "admin")
//                        .requestMatchers(HttpMethod.POST, "/api/students").hasAnyRole("manager", "admin")
//                        .requestMatchers(HttpMethod.PUT, "/api/students/**").hasAnyRole("manager", "admin")
//                        .requestMatchers(HttpMethod.DELETE, "/api/students/**").hasRole("admin")
//        );


        //        CACH 2

        httpSecurity.authorizeHttpRequests(new Customizer<AuthorizeHttpRequestsConfigurer<org.springframework.security.config.annotation.web.builders.HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>() {
            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry authorizationManagerRequestMatcherRegistry) {
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.GET, "/api/students").hasAnyRole("TEACHER", "MANAGER", "ADMIN");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.GET, "/api/students/**").hasAnyRole("TEACHER", "MANAGER", "ADMIN");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.POST, "/api/students").hasAnyRole("MANAGER", "ADMIN");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.PUT, "/api/students/**").hasAnyRole("MANAGER", "ADMIN");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.DELETE, "/api/students/**").hasRole("ADMIN");
            }
        });


        httpSecurity.httpBasic(Customizer.withDefaults());

        //csrf - cross site request forgery
        httpSecurity.csrf(csrf -> csrf.disable());

        return httpSecurity.build();
    }

}
