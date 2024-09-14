package org.sistema.graduados.graduados_backend.model.jobPosts;

public class Salary {
    private Currency currency;
    private double amount;
    private String period;

    public Salary() {
    }

    public Salary(Currency currency, double amount, String period) {
        this.currency = currency;
        this.amount = amount;
        this.period = period;
    }

    public Currency getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }

    public String getPeriod() {
        return period;
    }
}
