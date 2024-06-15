package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.UserCreateDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponseDTO> getUsers() {
        return List.of();
    }

    @Override
    public UserResponseDTO createUser(UserCreateDTO userCreateDTO) {
        return null;
    }
}
