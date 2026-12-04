package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.exception.UserNotFoundException;
import com.amarok36.SkatReports.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto getByLogin(String login) {
        User user = userRepository.findByAccountLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь " + login + " не найден"));
        return UserDto.fromEntity(user);
    }

    public UserDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Пользователь с id=" + id + " не найден"));
        return UserDto.fromEntity(user);
    }

    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
                .map(UserDto::fromEntity)
                .toList();
    }
}