package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public UserDto getByLogin(String login) throws Exception {
        User user = userRepository.findByAccountLogin(login)
                .orElseThrow(() -> new Exception("Пользователь не найден: " + login));
        return UserDto.fromEntity(user);
    }
}