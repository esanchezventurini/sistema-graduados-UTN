package org.sistema.graduados.graduados_backend.dto.statistics;

import java.util.List;

public record UnemployedUser(String firstName,
                             String lastName,
                             String phone,
                             String email,
                             List<String> abilities) {
}
