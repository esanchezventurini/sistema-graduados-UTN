package org.sistema.graduados.graduados_backend.exception.Community;

public class NotACommunityAdminException extends RuntimeException {
    public NotACommunityAdminException(String message) {
        super(message);
    }
}
