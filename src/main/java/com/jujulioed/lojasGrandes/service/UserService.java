package com.jujulioed.lojasGrandes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.jujulioed.lojasGrandes.dto.UserDTO;
import com.jujulioed.lojasGrandes.entity.User;
import com.jujulioed.lojasGrandes.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findUsers(int page, int size) {
        int offset = (page - 1) * size;
        return this.userRepository.findUsers(size, offset);
    }

    public Optional<User> findUser(Long id) {
        return this.userRepository.findById(id);
    }

    public void saveUser(UserDTO userDTO) {
        User user = new User(userDTO);
        int savedUser = this.userRepository.save(user);
        Assert.state(savedUser == 1, "Error saving: " + user.getName());
    }

    public void updateUser(Long id, User user) {
        int updatedUser = this.userRepository.update(user, id);
        if (updatedUser == 0) {
            throw new RuntimeException("User not found to be updated");
        }
    }

    public void delete(Long id) {
        int delete = userRepository.delete(id);
        if (delete == 0) {
            throw new RuntimeException("User not found to be deleted.");
        }
    }

}
