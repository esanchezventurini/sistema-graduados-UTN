package org.sistema.graduados.graduados_backend.exception.Token;

public class TokenInvalidOrExpiredException extends RuntimeException {
    public TokenInvalidOrExpiredException(String message) {
        super(message);
    }
}
