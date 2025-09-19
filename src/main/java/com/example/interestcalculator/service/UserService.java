// UserService.java
package com.example.interestcalculator.service;

import com.example.interestcalculator.entity.User;
import com.example.interestcalculator.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    public Optional<User> getUserByName(String name) {
        return userRepository.findByName(name);
    }
    
    public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        
        user.setName(userDetails.getName());
        user.setDate(userDetails.getDate());
        user.setAmount(userDetails.getAmount());
        user.setRateOfInterest(userDetails.getRateOfInterest());
        user.setMobileNumber(userDetails.getMobileNumber());
        user.setVillage(userDetails.getVillage());
        
        return userRepository.save(user);
    }
}