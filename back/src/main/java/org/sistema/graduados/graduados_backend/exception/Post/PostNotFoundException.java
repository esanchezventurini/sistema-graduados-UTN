package org.sistema.graduados.graduados_backend.exception.Post;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(String message) {
        super(message);
    }
}
