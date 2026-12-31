package com.example.todo_backend.models;

import jakarta.persistence.*;

@Entity // Database table of users
@Table(name = "users") 
public class User {
    
    @Id // Primary key 
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremented ID
    private Long userID;

    // Unique username for each user, not nullable
    @Column(nullable = false, unique = true)
    private String username;

    // Password for user authentication, not nullable
    @Column(nullable = false)
    private String password;

    // Constructors
    public User() {
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and Setters
    public Long getUserID() {
        return userID;
    }

    public void setUserID(Long userID) {
        this.userID = userID;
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
}
