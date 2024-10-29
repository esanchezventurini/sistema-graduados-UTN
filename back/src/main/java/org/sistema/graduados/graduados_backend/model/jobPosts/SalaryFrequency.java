package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;

@Getter
public enum SalaryFrequency {
    HOURLY("por hora"),
    WEEKLY("semanales"),
    MONTHLY("mensuales"),
    YEARLY("anuales");

    private final String translation;

    SalaryFrequency(String translation) {
        this.translation = translation;
    }
}
