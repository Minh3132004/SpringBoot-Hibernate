package com.example.MVCSecuritySuDungJPA.service;

import com.example.MVCSecuritySuDungJPA.dao.RoleRepository;
import com.example.MVCSecuritySuDungJPA.dao.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.MVCSecuritySuDungJPA.entity.User;
import com.example.MVCSecuritySuDungJPA.entity.Role;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;


@Service
public class UserService implements UserServiceInterface{

    private UserRepository userRepository;
    private RoleRepository roleRepository;

    @Autowired
    public UserService(UserRepository userRepository , RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

//    @PostConstruct
//    public void insertUser() {
//        Role role1 = new Role();
//        role1.setAuthority("ROLE_USER");
//
//        Collection<Role> roles = new ArrayList<>();
//        roles.add(role1);
//
//        User user1 = new User();
//        user1.setUsername("minh313");
//        user1.setPassword($2a$12$nIy6oqI4iAlVfLPwqppIGOAcLKcwPAZrrKbdQEenE6CwnLTVk.q5m);
//        user1.setEnabled(true);
//        user1.setFirstName("Vu");
//        user1.setLastName("Minh");
//        user1.setEmail("minh313@gmail.com");
//        user1.setRoles(roles);
//
//        userRepository.save(user1);
//    }



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if(user == null) {
            throw new UsernameNotFoundException(username);
        }
        return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),rolesToAuthorities(user.getRoles()));
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public Collection<? extends GrantedAuthority> rolesToAuthorities(Collection<Role> roles) {
        return  roles.stream().map(role -> new SimpleGrantedAuthority(role.getAuthority())).collect(Collectors.toList());
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
