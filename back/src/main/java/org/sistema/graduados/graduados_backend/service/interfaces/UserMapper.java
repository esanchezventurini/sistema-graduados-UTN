package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.statistics.WorkingAbroadUser;
import org.sistema.graduados.graduados_backend.model.Users.User;

import java.util.List;

public interface UserMapper {
    UserResponseDTO mapToUserResponseDTO(User user);
    List<UserResponseDTO> mapToUserResponseDTOList(List<User> users);
    List<WorkingAbroadUser> mapToWorkingAbroadUserList(List<User> users);
}
