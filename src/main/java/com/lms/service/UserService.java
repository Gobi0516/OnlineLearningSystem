package com.lms.service;

import com.lms.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    
    User saveUser(User user);
    
    Optional<User> findById(Long id);
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    Optional<User> findByUsernameOrEmail(String usernameOrEmail);
    
    List<User> findAllUsers();
    
    User updateUser(User user);
    
    void deleteUser(Long id);
    
    void deactivateUser(Long id);
    
    void activateUser(Long id);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}