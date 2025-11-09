package com.learning.Todo.controller;

import com.learning.Todo.DTO.SignupUserDTO;
import com.learning.Todo.security.JwtService;
import com.learning.Todo.services.UserServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {"http://localhost:3000","https://gid-frontend-d18ozn4xy-ragavan0701s-projects.vercel.app"})
@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserServiceInterface userServiceInterface;
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Validated @RequestBody SignupUserDTO signupUserDTO) {
        try {
            String username = signupUserDTO.getUsername();
            String password = signupUserDTO.getPassword();

            // check if user already exists
            boolean exists = userServiceInterface.alreadyexist(username);
            if (exists) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Username already exists");
            }

            // create user
            userServiceInterface.creatUser(username, password);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User created successfully");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody SignupUserDTO loginUser) {
        try {
            String username = loginUser.getUsername();
            String password = loginUser.getPassword();

            boolean exists = userServiceInterface.alreadyexist(username);
            if (!exists) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }

            boolean valid = userServiceInterface.validateUser(username, password);
            if (!valid) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
            }

            String token = jwtService.generateToken(username);
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

}
