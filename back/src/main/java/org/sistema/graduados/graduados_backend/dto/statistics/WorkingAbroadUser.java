package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;

@Getter
public class WorkingAbroadUser {
    private final String firstName;
    private final String lastName;
    private final String country;
    private final String phone;
    private final String email;
    private final String currentEmployer;

    public WorkingAbroadUser(String firstName,
                             String lastName,
                             String country,
                             String phone,
                             String email,
                             String currentEmployer) {
        this.country = country;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.currentEmployer = currentEmployer;
    }
}
