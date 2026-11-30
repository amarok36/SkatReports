package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.repository.UserRepository;
import com.amarok36.SkatReports.security.jwt.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private static final String JWT_COOKIE_NAME = "jwt-token";

    // время жизни куки в секундах
    private static final int COOKIE_MAX_AGE_SECONDS = 24 * 60 * 60; // 24 часа

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtService jwtService,
                          UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> request,
                                                     HttpServletResponse response) {
        String login = request.get("login");
        String password = request.get("password");

        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Логин и пароль обязательны"));
        }

        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(login.trim(), password)
            );
        } catch (AuthenticationException e) {
            log.warn("Неудачная попытка входа '{}': {}", login, e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Неверный логин или пароль"));
        }

        User user = userRepository.findByAccountLogin(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Профиль пользователя не найден: " + authentication.getName()));

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("fullName", user.getFullName());
        if (user.getPosition() != null) {
            extraClaims.put("position", user.getPosition().getTitle());
        }

        String token = jwtService.generateToken(authentication.getName(), extraClaims);
        response.addCookie(buildJwtCookie(token, COOKIE_MAX_AGE_SECONDS));

        log.info("Пользователь '{}' успешно залогинился", authentication.getName());

        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpServletResponse response) {
        response.addCookie(buildJwtCookie("", 0));
        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    private Cookie buildJwtCookie(String value, int maxAge) {
        Cookie cookie = new Cookie(JWT_COOKIE_NAME, value);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(maxAge);
        return cookie;
    }
}