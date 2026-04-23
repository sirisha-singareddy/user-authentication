package com.sirisha.userauthapi.controller;

import com.sirisha.userauthapi.entity.User;
import com.sirisha.userauthapi.service.UserService;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user)
    {
        System.out.println(user);
        User savedUser = userService.registerUser(user);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers()
    {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email)
    {
        User userOpt = userService.findByEmail((email));
        return ResponseEntity.ok(userOpt);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User loginRequest)
    {
        String token = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        return ResponseEntity.ok(token);

    }
}
