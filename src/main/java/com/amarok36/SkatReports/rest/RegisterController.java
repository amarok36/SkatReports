package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.dto.RegisterRequest;
import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.service.RegisterService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class RegisterController {

    private static final Logger log = LoggerFactory.getLogger(RegisterController.class);

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody @Valid RegisterRequest request) {
        UserDto created = registerService.register(request);

        log.info("Пользователь {} зарегистрирован", created.getLogin());

        return ResponseEntity.ok(Map.of("message", "Пользователь " + created.getLogin() + " зарегистрирован"));
    }
}
