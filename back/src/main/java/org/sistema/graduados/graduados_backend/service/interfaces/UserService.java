package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.CredentialResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserResponseDTO> getUsers();
    UserResponseDTO getCurrentUserWithAbilities();
    User getCurrentUser();
    UserResponseDTO getCurrentUserDTO();
    UserResponseDTO getUserById(String userId);
    UserResponseDTO createUser(RegisterUserDTO userCreateDTO);
    void updatePassword(String email, String newPassword);
    VerifyAccountExistenceResponse verifyExistence(String email, DocumentIdentifier documentIdentifier);
    boolean currentUserIsAdmin();
    User findById(String userId);
    UserResponseDTO updateUser(UpdateUserDTO userDTO);
    LoginResponseDTO updateValidation(String email);
    List<AdminUserResponseDTO> getAdminUsers();
    List<UserResponseDTO> getAllGraduates();
    AdminUserResponseDTO createAdminUser(CreateAdminUserDTO adminUserDTO);
    void deleteAdminUser(String userId);
    Boolean validateDocumentIdentifier(DocumentType type, String valueDoc);
    Boolean validatePendingUser(DocumentType documentType, String documentValue);
    List<UserResponseDTO> getPendingUsers();
    UserResponseDTO approveUser(String userId);
    void rejectUser(String userId, String rejectionReason);
    CredentialResponseDTO getCredential(String userId, String university);
    void updateUser(User user);
    void updateUniversityGraduations(String oldUniversity, String newUniversity);
    void createExampleGraduates();
}
