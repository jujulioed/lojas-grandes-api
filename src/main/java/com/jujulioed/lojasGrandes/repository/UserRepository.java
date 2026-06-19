package com.jujulioed.lojasGrandes.repository;

import java.util.List;
import java.util.Optional;

import com.jujulioed.lojasGrandes.entity.User;

public interface UserRepository {
    Optional<User> findById(Long id);
    List<User> findUsers(int size, int offset);
    Integer save(User user);
    Integer update(User user, Long id);
    Integer delete(Long id);
}
