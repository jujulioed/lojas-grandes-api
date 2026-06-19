package com.jujulioed.lojasGrandes.repository;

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
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<User> findUsers(int size, int offset) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Integer save(User user) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Integer update(User user, int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Integer delete(User user, int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
