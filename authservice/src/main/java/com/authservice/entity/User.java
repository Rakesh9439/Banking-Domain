package com.authservice.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // AUTO_INCREMENT
    private Long id;
    @Column(name = "name", nullable = false, length = 155)
    private String name;

    @Column(name="username",nullable = false, unique = true, length = 155)
    private String username;

    @Column(name = "email",nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "password", nullable = false, length = 155) // BCrypt encrypted password
    private String password;


    @Column(name = "role",length = 155)
    private String role;  // This is add




    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
