package com.example.MVCSecuritySuDungJPA.service;
import com.example.MVCSecuritySuDungJPA.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserServiceInterface extends UserDetailsService {
    public User findByUsername(String username);
}
