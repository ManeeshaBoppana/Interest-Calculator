// UserController.java
package com.example.interestcalculator.controller;

import com.example.interestcalculator.entity.User;
import com.example.interestcalculator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // Get user details by name (for view functionality)
    @GetMapping("/search/{name}")
    public ResponseEntity<Map<String, Object>> getUserByName(@PathVariable String name) {
        Optional<User> user = userService.getUserByName(name);
        if (user.isPresent()) {
            User u = user.get();
            Map<String, Object> userDetails = new HashMap<>();
            userDetails.put("name", u.getName());
            userDetails.put("date", u.getDate());
            userDetails.put("mobileNumber", u.getMobileNumber());
            userDetails.put("village", u.getVillage());
            userDetails.put("amount", u.getAmount());
            userDetails.put("rateOfInterest", u.getRateOfInterest());
            userDetails.put("interest", u.calculateInterest());
            userDetails.put("totalAmount", u.calculateTotalAmount());
            return ResponseEntity.ok(userDetails);
        }
        return ResponseEntity.notFound().build();
    }
    
    // Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }
    
    // Update user
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            Map<String, Boolean> response = new HashMap<>();
            response.put("deleted", Boolean.TRUE);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}