package org.sistema.graduados.graduados_backend.exception.Community;

public class NotACommunityMemberException extends RuntimeException {
    public NotACommunityMemberException(String message) {
        super(message);
    }
}
