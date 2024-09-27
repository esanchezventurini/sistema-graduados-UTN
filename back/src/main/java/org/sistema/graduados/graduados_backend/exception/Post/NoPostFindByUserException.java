package org.sistema.graduados.graduados_backend.exception.Post;

public class NoPostFindByUserException extends RuntimeException {
    public NoPostFindByUserException(String message) {
        super(message);
    }
}
