package com.example.security.controllers;

import com.example.security.entity.User;
import com.example.security.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {
    private final UserService userService;

    public HelloController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/public")
    public String publicHello() {
        return "Hello Public";
    }

    @GetMapping("/admin")
    public String adminHello() {
        return "Hello Admin";
    }

    @GetMapping("/user")
    public String userHello() {
        return "Hello User";
    }

    @PostMapping("/public/save-user")
    public String saveUser(@RequestBody User user) {
        userService.saveUser(user);
        return "Saved";
    }
}
