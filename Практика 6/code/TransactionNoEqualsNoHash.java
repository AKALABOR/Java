import java.time.LocalDate;

public class TransactionNoEqualsNoHash {
    private String id;
    private double amount;
    private LocalDate date;

    public TransactionNoEqualsNoHash(String id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "TransactionNoEqualsNoHash{id='" + id + "', amount=" + amount + ", date=" + date + "}";
    }
}
