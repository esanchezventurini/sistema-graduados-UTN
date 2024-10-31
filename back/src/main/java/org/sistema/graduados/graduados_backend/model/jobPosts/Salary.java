package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Salary {
    private Currency currency;

    private double amount;

    private JobPeriod period;

    private SalaryFrequency frequency;

    public Salary() {
    }

    public Salary(Currency currency, double amount, JobPeriod period, SalaryFrequency frequency) {
        this.currency = currency;
        this.amount = amount;
        this.period = period;
        this.frequency = frequency;
    }
}
