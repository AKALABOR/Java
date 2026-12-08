import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransferTest {

    @Test
    void feeShouldCalculateHalfPercentWhenAboveMinimum() {
        double amount = 2000.0;

        double actual = Transfer.fee(amount);

        assertEquals(10.0, actual, 0.001);
    }

    @Test
    void feeShouldThrowExceptionWhenAmountBelowMinimum() {
        double amount = 5.0;

        assertThrows(IllegalArgumentException.class, () -> Transfer.fee(amount));
    }

    @Test
    void feeShouldReturnMinimum5WhenHalfPercentIsLess() {
        double amount = 100.0;

        double actual = Transfer.fee(amount);

        assertEquals(5.0, actual, 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5.0",
            "1000, 5.0",
            "100000, 500.0"
    })
    void feeOnValidBoundaries(double amount, double expected) {
        double actual = Transfer.fee(amount);

        assertEquals(expected, actual, 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {9.99, 100000.01})
    void feeOutsideBoundariesThrowsException(double amount) {
        assertThrows(IllegalArgumentException.class, () -> Transfer.fee(amount));
    }
}
