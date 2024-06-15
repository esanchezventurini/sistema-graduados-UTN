package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.UserCreateDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.mapper = new ModelMapper();
    }

    @Override
    public List<UserResponseDTO> getUsers() {
        var users = userRepository.getUsers();
        return users.stream()
                .map(user -> mapper.map(user, UserResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO createUser(UserCreateDTO userCreateDTO) {
        User user = mapper.map(userCreateDTO, User.class);
        var userCreated = userRepository.createUser(user);
        return mapper.map(userCreated, UserResponseDTO.class);
    }
}
