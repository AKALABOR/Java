import java.time.LocalDate;
import java.util.Objects;

public class Transaction {
    private final String id;
    private final String category;
    private final double amount;
    private final LocalDate date;

    public Transaction(String id, String category, double amount, LocalDate date) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public static Transaction parse(String line) {
        String[] parts = line.split(";");
        return new Transaction(
                parts[0].trim(),
                parts[1].trim(),
                Double.parseDouble(parts[2].trim()),
                LocalDate.parse(parts[3].trim())
        );
    }

    public String getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Transaction)) {
            return false;
        }
        Transaction other = (Transaction) o;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
