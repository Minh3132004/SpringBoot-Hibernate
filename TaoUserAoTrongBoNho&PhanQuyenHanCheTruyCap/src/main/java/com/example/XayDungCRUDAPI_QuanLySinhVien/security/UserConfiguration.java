package com.example.XayDungCRUDAPI_QuanLySinhVien.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class UserConfiguration {

    //Add user
    @Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
        UserDetails tung = User.withUsername("tung").password("{noop}tung123456").roles("teacher").build();
        UserDetails tuan = User.withUsername("tuan").password("{noop}tuan123456").roles("manager").build();
        UserDetails tinh = User.withUsername("tinh").password("{noop}tinh123456").roles("admin").build();
        return new InMemoryUserDetailsManager(tung, tuan, tinh);
    }


    //Set phan quyen cho user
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
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.GET, "/api/students").hasAnyRole("teacher", "manager", "admin");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.GET, "/api/students/**").hasAnyRole("teacher", "manager", "admin");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.POST, "/api/students").hasAnyRole("manager", "admin");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.PUT, "/api/students/**").hasAnyRole("manager", "admin");
                authorizationManagerRequestMatcherRegistry.requestMatchers(HttpMethod.DELETE, "/api/students/**").hasRole("admin");
            }
        });


        httpSecurity.httpBasic(Customizer.withDefaults());

        //csrf - cross site request forgery
        httpSecurity.csrf(csrf -> csrf.disable());

        return httpSecurity.build();
    }

}
