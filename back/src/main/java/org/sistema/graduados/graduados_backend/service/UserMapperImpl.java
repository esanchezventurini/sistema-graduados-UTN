package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.statistics.UnemployedUser;
import org.sistema.graduados.graduados_backend.dto.statistics.WorkingAbroadUser;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesMapper;
import org.sistema.graduados.graduados_backend.service.interfaces.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserMapperImpl implements UserMapper {
    AbilitiesMapper abilitiesMapper;
    private final ModelMapper mapper;

    public UserMapperImpl(AbilitiesMapper abilitiesMapper) {
        this.abilitiesMapper = abilitiesMapper;
        this.mapper = new ModelMapper();
    }

    @Override
    public UserResponseDTO mapToUserResponseDTO(User user) {
        var userDTO = mapper.map(user, UserResponseDTO.class);
        userDTO.setWorkHistories(abilitiesMapper.mapToWorkHistoryDTOList(user.getWorkHistories()));
        userDTO.setEducationalHistories(abilitiesMapper.mapToEducationalHistoryDTOList(user.getEducationalHistories()));
        userDTO.setAbilities(user.getAbilities().stream().map(Ability::getAbility).collect(Collectors.toSet()));
        return userDTO;
    }

    @Override
    public List<WorkingAbroadUser> mapToWorkingAbroadUserList(List<User> users) {
        return users.stream().map(this::mapToWorkingAbroadUser).toList();
    }

    @Override
    public List<UnemployedUser> mapToUnemployedUserList(List<User> users) {
        return users.stream().map(this::mapToUnemployedUser).toList();
    }

    private WorkingAbroadUser mapToWorkingAbroadUser(User user) {
        var currentJob = user.getCurrentJob();

        return new WorkingAbroadUser(user.getFirstName(),
                user.getLastName(),
                currentJob.getEmployerCountry().name(),
                user.getPhone(),
                user.getEmail(),
                currentJob.getEmployerName());
    }

    private UnemployedUser mapToUnemployedUser(User user) {
        var userAbilities = user.getAbilities().stream().map(x -> x.getAbility()).toList();

        return new UnemployedUser(user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getEmail(),
                userAbilities);
    }
}