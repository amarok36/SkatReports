package com.amarok36.SkatReports.service;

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
    public User getByLogin(String login) throws Exception {
        return userRepository.findByAccountLogin(login)
                .orElseThrow(() -> new Exception("Пользователь не найден: " + login));
    }
}