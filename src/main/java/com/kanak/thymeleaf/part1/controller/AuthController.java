package com.kanak.thymeleaf.part1.controller;

import com.kanak.thymeleaf.part1.entity.User;
import com.kanak.thymeleaf.part1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {

        if (userRepository
                .findByUsername(username)
                .isPresent()) {

            model.addAttribute(
                    "error",
                    "User already exists"
            );

            return "register";
        }

        User user = new User();

        user.setUsername(username);

        // Save plain text password
        user.setPassword(password);

        userRepository.save(user);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {

        User user =
                userRepository
                        .findByUsername(username)
                        .orElse(null);

        if (user == null) {

            model.addAttribute(
                    "error",
                    "User not found"
            );

            return "login";
        }

        // Compare plain text passwords
        if (!user.getPassword().equals(password)) {

            model.addAttribute(
                    "error",
                    "Invalid Password"
            );

            return "login";
        }

        model.addAttribute(
                "username",
                username
        );

        return "welcome";
    }
}