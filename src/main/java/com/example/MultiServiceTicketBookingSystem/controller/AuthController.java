package com.example.MultiServiceTicketBookingSystem.controller;

import com.example.MultiServiceTicketBookingSystem.dto.LoginRequestDTO;
import com.example.MultiServiceTicketBookingSystem.dto.LoginResponseDTO;
import com.example.MultiServiceTicketBookingSystem.dto.UserDTO;
import com.example.MultiServiceTicketBookingSystem.dto.UserRegistrationDTO;
import com.example.MultiServiceTicketBookingSystem.model.User;
import com.example.MultiServiceTicketBookingSystem.service.UserService;
import com.example.MultiServiceTicketBookingSystem.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    // Endpoint for user registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDTO registrationDTO) {
        if (userService.existsByEmail(registrationDTO.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email already registered.");
        }
        User registeredUser = userService.registerUser(registrationDTO);

        UserDTO userDTO = new UserDTO();
        userDTO.setId(registeredUser.getId());
        userDTO.setFullName(registeredUser.getFullName());
        userDTO.setEmail(registeredUser.getEmail());
        userDTO.setRole(registeredUser.getRole());

        return ResponseEntity.status(HttpStatus.CREATED).body(userDTO);
    }

    // Endpoint for user login and JWT token generation
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDTO.getEmail(), loginRequestDTO.getPassword())
            );

            // If authentication is successful, generate a token
            UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequestDTO.getEmail());
            String token = jwtUtil.generateToken(loginRequestDTO.getEmail());

            // Get user role
            String role = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.joining(","));

            LoginResponseDTO response = new LoginResponseDTO();
            response.setToken(token);
            response.setUserId(userService.findUserByEmail(loginRequestDTO.getEmail()).getId());
            response.setEmail(loginRequestDTO.getEmail());
            response.setRole(role);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password.");
        }
    }
}
