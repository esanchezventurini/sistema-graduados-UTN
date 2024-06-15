package org.sistema.graduados.graduados_backend.repository;

import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    List<User> users;

    public UserRepositoryImpl() {
        users = new ArrayList<>();
    }

    @Override
    public List<User> getUsers() {
        return users;
    }

    @Override
    public User createUser(User user) {
        users.add(user);
        return user;
    }
}
