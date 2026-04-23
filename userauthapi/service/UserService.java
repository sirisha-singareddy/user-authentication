package com.sirisha.userauthapi.service;
import com.sirisha.userauthapi.config.JwtUtil;
import com.sirisha.userauthapi.entity.User;
import com.sirisha.userauthapi.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.*;
import com.sirisha.userauthapi.exception.UserNotFoundException;
import java.util.*;
@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private BCryptPasswordEncoder encoder;
    public User registerUser(User user)
    {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    public List<User> getAllUsers()
    {
        return userRepo.findAll();
    }

    public User findByEmail(String email)
    {
        return userRepo.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found"));
    }
    //validation
    public String login(String email, String rawPassword) {
        Optional<User> userOpt = userRepo.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (encoder.matches(rawPassword, user.getPassword())) {
                return jwtUtil.generateToken(user.getEmail());
            }
        }

        throw new RuntimeException("Invalid email or password");
    }




}
