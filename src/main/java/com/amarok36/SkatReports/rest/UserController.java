package com.amarok36.SkatReports.rest;

import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> me(Authentication authentication) throws Exception {
        return ResponseEntity.ok(userService.getByLogin(authentication.getName()));
    }
}