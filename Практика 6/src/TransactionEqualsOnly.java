import java.time.LocalDate;
import java.util.Objects;

public class TransactionEqualsOnly {
    private final String id;
    private final double amount;
    private final LocalDate date;

    public TransactionEqualsOnly(String id, double amount, LocalDate date) {
        this.id = id;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TransactionEqualsOnly)) {
            return false;
        }
        TransactionEqualsOnly other = (TransactionEqualsOnly) o;
        return Objects.equals(id, other.id);
    }
}
