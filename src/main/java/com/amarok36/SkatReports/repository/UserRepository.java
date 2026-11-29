package com.amarok36.SkatReports.repository;

import com.amarok36.SkatReports.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u " +
            "JOIN FETCH u.account a " +
            "LEFT JOIN FETCH u.position " +
            "WHERE a.login = :login")
    Optional<User> findByAccountLogin(@Param("login") String login);
}