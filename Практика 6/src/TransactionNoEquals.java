import java.time.LocalDate;

public class TransactionNoEquals {
    private final String id;
    private final double amount;
    private final LocalDate date;

    public TransactionNoEquals(String id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    public String getId() {
        return id;
    }
}
