package com.jujulioed.lojasGrandes.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    @GetMapping("/test")
    public String alive() {
        return "Server ON";
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(
        @PathVariable("id") Long id
    ) {
        logger.info("endpoint accessed: user/{id}");

    }
}
