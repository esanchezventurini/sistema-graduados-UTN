package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import lombok.Setter;

public class Salary {
    @Getter
    @Setter
    private Currency currency;

    @Getter
    @Setter
    private double amount;

    @Getter
    @Setter
    private JobPeriod period;

    public Salary() {
    }

    public Salary(Currency currency, double amount, JobPeriod period) {
        this.currency = currency;
        this.amount = amount;
        this.period = period;
    }
}
