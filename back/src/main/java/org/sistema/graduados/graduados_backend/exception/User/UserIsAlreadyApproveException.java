package org.sistema.graduados.graduados_backend.exception.User;

public class UserIsAlreadyApproveException extends RuntimeException {
    public UserIsAlreadyApproveException(String message) {
        super(message);
    }
}
