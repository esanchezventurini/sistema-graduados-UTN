package org.sistema.graduados.graduados_backend.service.interfaces;

import java.util.List;

public interface RedisSearcher {
    List<String> searchAbilities(String prefix);
    List<String> searchJobTitles(String prefix);
}
