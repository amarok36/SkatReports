package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.LoginRequest;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.exception.AuthException;
import com.amarok36.SkatReports.repository.UserRepository;
import com.amarok36.SkatReports.security.jwt.JwtService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public String login(LoginRequest request) {
        String login = request.getLogin().trim();
        String password = request.getPassword().trim();

        Authentication authentication;

        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(login, password)
            );
        } catch (AuthenticationException e) {
            log.warn("Неудачная попытка входа: {}", e.getClass().getSimpleName());
            throw new AuthException("Неверный логин или пароль");
        }

        User user = userRepository.findByAccountLogin(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Аккаунт пользователя не найден: " + authentication.getName()));

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("fullName", user.getFullName());
        if (user.getPosition() != null) {
            extraClaims.put("position", user.getPosition().getTitle());
        }

        return jwtService.generateToken(authentication.getName(), extraClaims);
    }

}
