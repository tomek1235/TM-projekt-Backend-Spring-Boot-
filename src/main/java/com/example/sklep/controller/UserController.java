package com.example.sklep.controller;

import com.example.sklep.model.User;
import com.example.sklep.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        try {
            if (service.userExists(user.getLogin())) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", false);
                response.put("message", "Użytkownik o takim loginie już istnieje");
                return response;
            }

            User registered = service.register(user);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("userId", registered.getId());
            response.put("login", registered.getLogin());
            return response;
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Błąd rejestracji: " + e.getMessage());
            return response;
        }
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> creds) {
        try {
            Optional<User> u = service.login(creds.get("login"), creds.get("haslo"));
            Map<String, Object> response = new HashMap<>();
            if (u.isPresent()) {
                response.put("success", true);
                response.put("userId", u.get().getId());
                response.put("login", u.get().getLogin());
            } else {
                response.put("success", false);
                response.put("message", "Nieprawidłowy login lub hasło");
            }
            return response;
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Błąd logowania: " + e.getMessage());
            return response;
        }
    }
}