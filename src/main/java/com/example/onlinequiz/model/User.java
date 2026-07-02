package com.example.onlinequiz.model; // package for domain model classes

import jakarta.persistence.Entity; // JPA annotation to map the class to a database table
import jakarta.persistence.GeneratedValue; // JPA annotation for auto-generated primary keys
import jakarta.persistence.GenerationType; // Strategy for primary key generation
import jakarta.persistence.Id; // JPA annotation to mark the entity id field
import jakarta.persistence.Table; // JPA annotation to configure table name

@Entity // Marks this class as a persistent JPA entity
@Table(name = "users") // Stores user data in the users table
public class User {

    @Id // Primary key for the User entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment identifier generation
    private Long id; // Unique ID for each registered user

    private String username; // Username used to log in
    private String password; // Plaintext password for login (demo only)

    public User() {
        // Default constructor required by JPA
    }

    public User(String username, String password) {
        // Convenience constructor for creating new users
        this.username = username;
        this.password = password;
    }

    public Long getId() {
        return id; // Returns the generated user ID
    }

    public void setId(Long id) {
        this.id = id; // Sets the generated user ID
    }

    public String getUsername() {
        return username; // Returns the username
    }

    public void setUsername(String username) {
        this.username = username; // Sets the username value
    }

    public String getPassword() {
        return password; // Returns the password
    }

    public void setPassword(String password) {
        this.password = password; // Sets the password value
    }
}
