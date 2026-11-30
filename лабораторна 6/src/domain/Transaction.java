package domain;

import java.time.LocalDate;

public class Transaction {
    private final String id;
    private final String iban;
    private final double amount;
    private final LocalDate date;

    public Transaction(String id, String iban, double amount, LocalDate date) {
        this.id = id;
        this.iban = iban;
        this.amount = amount;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getIban() {
        return iban;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
