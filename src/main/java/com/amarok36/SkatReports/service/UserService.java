package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public UserDto getByLogin(String login) {
        User user = userRepository.findByAccountLogin(login)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден: " + login));
        return UserDto.fromEntity(user);
    }

    @Transactional(readOnly = true)
    public UserDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь с id=" + id + " не найден"));
        return UserDto.fromEntity(user);
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(UserDto::fromEntity)
                .toList();
    }
}