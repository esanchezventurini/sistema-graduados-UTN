package org.sistema.graduados.graduados_backend.exception.Post;

public class UserUnauthorizedException extends RuntimeException {
    public UserUnauthorizedException(String message) {
        super(message);
    }
}
