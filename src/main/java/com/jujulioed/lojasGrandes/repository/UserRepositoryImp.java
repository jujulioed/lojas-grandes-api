package com.jujulioed.lojasGrandes.repository;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import com.jujulioed.lojasGrandes.entity.User;

@Repository
public class UserRepositoryImp implements UserRepository {
    private final JdbcClient jdbc;

    public UserRepositoryImp(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Optional<User> findById(Long id) {
        return this.jdbc
            .sql("SELECT * FROM users WHERE id = :id")
            .param("id", id)
            .query(User.class)
            .optional();
    }

    @Override
    public List<User> findUsers(int size, int offset) {
        return this.jdbc
            .sql("SELECT * FROM users LIMIT :size OFFSET :offset")
            .param("size", size)
            .param("offset", offset)
            .query(User.class)
            .list();
    }

    @Override
    public Integer save(User user) {
        return this.jdbc
            .sql("INSERT INTO users (name, email, phone, address, user_active, created_at) VALUES (:name, :email, :phone, :address, :user_active, :created_at)")
            .param("name", user.getName())
            .param("email", user.getEmail())
            .param("phone", user.getTelephone())
            .param("address", user.getAddress())
            .param("user_active", true)
            .param("created_at", Instant.now().atOffset(ZoneOffset.UTC))
            .update();
    }

    @Override
     public Integer update(User user, Long id) {
        return this.jdbc
            .sql("UPDATE users SET name = :name, email = :email, phone = :phone, address = :address, user_active = :user_active WHERE id = :id")
            .param("name", user.getName())
            .param("email", user.getEmail())
            .param("phone", user.getTelephone())
            .param("address", user.getAddress())
            .param("user_active", user.isUserActive())
            .param("id", id)
            .update();
    }

    // Delete doesn't delete the registry, it only deactivate the user.
    @Override
    public Integer delete(Long id) {
        return this.jdbc
            .sql("UPDATE users SET user_active = false WHERE id = :id")
            .param("id", id)
            .update();
    }
}
