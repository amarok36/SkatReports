package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.dto.LoginRequest;
import com.amarok36.SkatReports.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private static final String JWT_COOKIE_NAME = "jwt-token";

    private final AuthService authService;
    private final long jwtExpirationMs;
    private final boolean cookieSecure;

    public AuthController(AuthService authService,
                          @Value("${jwt.expiration-ms}") long jwtExpirationMs,
                          @Value("${jwt.cookie-secure:true}") boolean cookieSecure) {
        this.authService = authService;
        this.jwtExpirationMs = jwtExpirationMs;
        this.cookieSecure = cookieSecure;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginRequest request,
                                                     HttpServletResponse response) {
        String token = authService.login(request);
        response.addHeader(HttpHeaders.SET_COOKIE, buildJwtCookie(token, jwtExpirationMs).toString());

        log.info("Пользователь '{}' успешно залогинился", request.getLogin());
        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpServletResponse response) {
        response.addHeader(HttpHeaders.SET_COOKIE, buildJwtCookie("", 0).toString());
        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    private ResponseCookie buildJwtCookie(String value, long maxAgeMs) {
        return ResponseCookie.from(JWT_COOKIE_NAME, value)
                .httpOnly(true)
                .secure(cookieSecure)
                .path("/")
                .sameSite("Strict")
                .maxAge(Duration.ofMillis(Math.max(maxAgeMs, 0)))
                .build();
    }
}