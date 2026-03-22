package com.locauto.auth.service;

import com.locauto.auth.dto.LoginRequest;
import com.locauto.auth.dto.LoginResponse;
import com.locauto.auth.dto.UserProfileDto;
import com.locauto.auth.entity.UserEntity;
import com.locauto.auth.repository.UserRepository;
import com.locauto.auth.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        UserEntity user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides");
        }

        return new LoginResponse(jwtService.generateToken(user.getEmail()), toDto(user), "Connexion securisee reussie");
    }

    @Override
    public UserProfileDto getProfile(String email) {
        return userRepository.findByEmailIgnoreCase(email)
                .map(this::toDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
    }

    private UserProfileDto toDto(UserEntity user) {
        return new UserProfileDto(user.getEmail(), user.getFullName(), user.getCity(), user.getPlan(), user.getAvatar());
    }
}
