package org.sistema.graduados.graduados_backend.service.interfaces;

public interface BlacklistService {
    void addToBlacklist(String token);
    boolean isInBlacklist(String token);
}
