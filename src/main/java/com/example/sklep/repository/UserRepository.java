package com.example.sklep.repository;

import com.example.sklep.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByLoginAndHaslo(String login, String haslo);
    Optional<User> findByLogin(String login);
}