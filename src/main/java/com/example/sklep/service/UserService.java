package com.example.sklep.service;

import com.example.sklep.model.User;
import com.example.sklep.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        return repo.save(user);
    }

    public Optional<User> login(String login, String haslo) {
        return repo.findByLoginAndHaslo(login, haslo);
    }

    public boolean userExists(String login) {
        return repo.findByLogin(login).isPresent();
    }
}