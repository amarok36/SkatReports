package com.amarok36.SkatReports.repository;

import com.amarok36.SkatReports.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByAccountLogin(String login);

    Optional<User> findById(Long id);

    List<User> findAll();
}