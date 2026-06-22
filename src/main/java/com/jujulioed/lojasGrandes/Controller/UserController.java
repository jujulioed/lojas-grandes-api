package com.jujulioed.lojasGrandes.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jujulioed.lojasGrandes.dto.UserDTO;
import com.jujulioed.lojasGrandes.entity.User;
import com.jujulioed.lojasGrandes.service.UserService;


@RestController
@RequestMapping("/user")
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/test")
    public String alive() {
        return "Server ON";
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<User>> getUser(
        @PathVariable("id") Long id
    ) {
        logger.info("endpoint accessed: user/{id}");
        Optional<User> user = this.userService.findUser(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping()
    public ResponseEntity<List<User>> getUsers(
        @RequestParam("page") int page,
        @RequestParam("size") int size
    ) {
        logger.info("endpoint accessed: user/");
        List<User> users = this.userService.findUsers(page, size);
        return ResponseEntity.ok(users);
    }

    @PostMapping()
    public ResponseEntity<Void> postUser(@RequestBody UserDTO user) {
        logger.info("endpoint acessed: POST => user/");
        this.userService.saveUser(user);        
        return ResponseEntity.status(201).build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> putUser(
        @PathVariable Long id,
        @RequestBody User user
    ) {
        logger.info("endpoint accessed: PUT => user/");
        this.userService.updateUser(id, user);
        var status = HttpStatus.NO_CONTENT;
        return ResponseEntity.status(status.value()).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        logger.info("endpoint acessed: DELETE => user/");
        this.userService.delete(id);
        return ResponseEntity.ok().build();
    }
}
