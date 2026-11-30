import java.time.LocalDate;
import java.util.Objects;

public class TransactionEqualsOnly {
    private String id;
    private double amount;
    private LocalDate date;

    public TransactionEqualsOnly(String id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TransactionEqualsOnly that = (TransactionEqualsOnly) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public String toString() {
        return "TransactionEqualsOnly{id='" + id + "', amount=" + amount + ", date=" + date + "}";
    }
}
