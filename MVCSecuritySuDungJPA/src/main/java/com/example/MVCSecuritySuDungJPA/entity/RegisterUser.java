package com.example.MVCSecuritySuDungJPA.entity;


import jakarta.validation.constraints.*;

import java.sql.Blob;

public class RegisterUser {
    @NotNull(message = "thong tin bat buoc")
    @Size(min = 4 , message = "Do dai toi thieu la 4")
    private String username;

    public RegisterUser() {
    }

    @NotNull(message = "thong tin bat buoc")
    @Pattern(regexp = "^(?=.[0-9])(?=.*[@#$^&+=!])(?=\\S+$).*$",
             message = "Mat khau phai chua it nhat mot ky tu dac biet")
    @Size(min = 4 , message = "Do dai toi thieu la 4")
    private String password;

    private boolean enabled;

    @NotBlank(message = "Thong tin bat buoc")
    private String firstName;

    @NotBlank(message = "Thong tin bat buoc")
    private String lastName;

    @Email
    @NotBlank(message = "thong tin bat buoc")
    private String email;

    private Blob avatar;

    public RegisterUser(String username, String password, boolean enabled, String firstName, String lastName, String email, Blob avatar) {
        this.username = username;
        this.password = password;
        this.enabled = enabled;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.avatar = avatar;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Blob getAvatar() {
        return avatar;
    }

    public void setAvatar(Blob avatar) {
        this.avatar = avatar;
    }
}
