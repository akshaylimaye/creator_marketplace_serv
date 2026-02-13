package com.creatorconnect.marketplace.service;

import com.creatorconnect.marketplace.dto.AuthResponse;
import com.creatorconnect.marketplace.dto.LoginRequest;
import com.creatorconnect.marketplace.dto.RegisterRequest;
import com.creatorconnect.marketplace.dto.UserDTO;
import com.creatorconnect.marketplace.entity.User;
import com.creatorconnect.marketplace.repository.UserRepository;
import com.creatorconnect.marketplace.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Check Instagram handle for creators
        if ("CREATOR".equalsIgnoreCase(request.getRole()) && 
            request.getInstagramHandle() != null && 
            userRepository.existsByInstagramHandle(request.getInstagramHandle())) {
            throw new RuntimeException("Instagram handle already registered");
        }

        // Create new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setRole(request.getRoleEnum());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setIsVerified(false);
        user.setIsActive(true);

        // Set role-specific fields
        if (user.getRole() == User.UserRole.CREATOR) {
            user.setInstagramHandle(request.getInstagramHandle());
            user.setNiche(request.getNiche());
            user.setBio(request.getBio());
        } else if (user.getRole() == User.UserRole.OWNER) {
            user.setBusinessName(request.getBusinessName());
            user.setBusinessRegistration(request.getBusinessRegistration());
            user.setWebsite(request.getWebsite());
            user.setBusinessDescription(request.getBusinessDescription());
        }

        user = userRepository.save(user);

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail(), user.getId(), user.getRole().toString());

        // Convert to DTO
        UserDTO userDTO = UserDTO.fromEntity(user);

        return new AuthResponse(token, userDTO);
    }

    public AuthResponse login(LoginRequest request) {
        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Get user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getIsActive()) {
            throw new RuntimeException("Account is deactivated");
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getEmail(), user.getId(), user.getRole().toString());

        // Convert to DTO
        UserDTO userDTO = UserDTO.fromEntity(user);

        return new AuthResponse(token, userDTO);
    }

    public UserDTO getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserDTO.fromEntity(user);
    }
}
