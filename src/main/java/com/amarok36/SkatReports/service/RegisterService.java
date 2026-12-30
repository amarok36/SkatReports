package com.amarok36.SkatReports.service;

import com.amarok36.SkatReports.dto.RegisterRequest;
import com.amarok36.SkatReports.dto.UserDto;
import com.amarok36.SkatReports.entity.Account;
import com.amarok36.SkatReports.entity.Position;
import com.amarok36.SkatReports.entity.User;
import com.amarok36.SkatReports.exception.RegisterException;
import com.amarok36.SkatReports.repository.AccountRepository;
import com.amarok36.SkatReports.repository.PositionRepository;
import com.amarok36.SkatReports.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class RegisterService {

    private static final String DEFAULT_ROLE = "USER";

    private final AccountRepository accountRepository;
    private final PositionRepository positionRepository;
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public RegisterService(AccountRepository accountRepository,
                           PositionRepository positionRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.positionRepository = positionRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserDto register(RegisterRequest request) {

        if (accountRepository.findByLogin(request.login().trim()).isPresent()) {
            throw new RegisterException("Логин уже занят");
        }

        if (!request.password().equals(request.retypePassword())) {
            throw new RegisterException("Пароли не совпадают");
        }

        if (request.dateOfBirth().plusYears(16).isAfter(LocalDate.now())) {
            throw new RegisterException("Возраст должен быть не меньше 16 лет");
        }

        if (userRepository.findByPersonnelNumber(request.personnelNumber().trim()).isPresent()) {
            throw new RegisterException("Табельный номер уже занят");
        }

        Account account = new Account();
        account.setLogin(request.login().trim());
        account.setPassword(passwordEncoder.encode(request.password()));
        account.setRole(DEFAULT_ROLE);
        account = accountRepository.save(account);

        Position position = positionRepository.findById(request.positionId())
                .orElseThrow(() -> new RegisterException("Должность не найдена"));

        User user = new User();
        user.setAccount(account);
        user.setPosition(position);
        user.setFullName(request.fullName().trim());
        user.setPersonnelNumber(request.personnelNumber().trim());
        user.setDateOfBirth(request.dateOfBirth());
        user.setIsActive(true);
        user = userRepository.save(user);

        return toDto(user);
    }

    private UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getAccount().getLogin(),
                user.getAccount().getRole(),
                user.getFullName(),
                user.getPersonnelNumber(),
                user.getDateOfBirth(),
                user.getIsActive(),
                user.getPosition().getId(),
                user.getPosition().getTitle()
        );
    }
}
