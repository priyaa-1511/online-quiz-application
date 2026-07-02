package com.example.onlinequiz.repository; // package for repository interfaces

import com.example.onlinequiz.model.User; // Import the User entity type
import org.springframework.data.jpa.repository.JpaRepository; // Spring Data repository base interface
import org.springframework.stereotype.Repository; // Marks this interface as a Spring repository bean

@Repository // Indicates this interface should be registered as a repository bean
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username); // Finds a registered user by username
}
