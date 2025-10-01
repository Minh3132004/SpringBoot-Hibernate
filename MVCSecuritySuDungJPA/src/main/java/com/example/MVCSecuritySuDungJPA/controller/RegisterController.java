package com.example.MVCSecuritySuDungJPA.controller;

import com.example.MVCSecuritySuDungJPA.dao.RoleRepository;
import com.example.MVCSecuritySuDungJPA.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import com.example.MVCSecuritySuDungJPA.entity.RegisterUser;
import com.example.MVCSecuritySuDungJPA.entity.User;
import com.example.MVCSecuritySuDungJPA.entity.Role;

import java.util.ArrayList;
import java.util.Collection;


@Controller
@RequestMapping("/register")
public class RegisterController {
    private UserService userService;
    private RoleRepository roleRepository;

    @Autowired
    public RegisterController(UserService userService , RoleRepository roleRepository) {
        this.userService = userService;
        this.roleRepository = roleRepository;
    }

    @InitBinder
    public void initBinder(WebDataBinder data) {
        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        data.registerCustomEditor(String.class, stringTrimmerEditor);
    }

    @GetMapping("/showRegisterForm")
    public String showRegisterForm(Model model) {
        RegisterUser registerUser = new RegisterUser();
        model.addAttribute("registerUser", registerUser);
        int x  = 0 ;

        return "register";
    }

    @PostMapping("/proccess")
    public String process(@Valid @ModelAttribute("registerUser") RegisterUser registerUser , BindingResult bindingResult , Model model , HttpSession session) {
        String username = registerUser.getUsername();

        //form validation
        if(bindingResult.hasErrors()) {
            return "register";
        }
        if(userService.findByUsername(username) != null) {
            model.addAttribute("registerUser", new RegisterUser());
            model.addAttribute("myerror","Tai khoan da ton tai");
            return "register";
        }else{
            BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

            User user = new User();

            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(registerUser.getPassword()));
            user.setEmail(registerUser.getEmail());
            user.setFirstName(registerUser.getFirstName());
            user.setLastName(registerUser.getLastName());

            Role roledefault = roleRepository.findByAuthority("ROLE_USER");
            Collection<Role> roles = new ArrayList<Role>();
            roles.add(roledefault);
            user.setRoles(roles);

            userService.save(user);

            //Thong bao thanh cong
            session.setAttribute("myuser", user);


            return "registersuccess";
        }

    }
}
