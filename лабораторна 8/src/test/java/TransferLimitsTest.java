import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.vendor.limits.Transfer;
import ua.vendor.limits.TransferLimits;
import ua.vendor.limits.Vendor;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransferLimitsTest {

    private static final ZoneId KYIV = ZoneId.of("Europe/Kyiv");
    private static final Instant NOW = ZonedDateTime.of(2026, 11, 15, 12, 0, 0, 0, KYIV).toInstant();
    private TransferLimits limits;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(NOW, KYIV);
        limits = Vendor.build(Integer.getInteger("build", 2), clock);
    }

    @Test
    void allowsExactSingleLimit20000() {
        assertTrue(limits.allowed(20_000.0, Collections.emptyList()));
    }

    @Test
    void rejectsAboveSingleLimit20000() {
        assertFalse(limits.allowed(20_000.01, Collections.emptyList()));
    }

    @Test
    void allowsExactDailyLimit50000() {
        List<Transfer> history = Arrays.asList(
                new Transfer(NOW.minusSeconds(3600), 20_000.0),
                new Transfer(NOW.minusSeconds(1800), 15_000.0)
        );
        assertTrue(limits.allowed(15_000.0, history));
    }

    @Test
    void rejectsAboveDailyLimit50000() {
        List<Transfer> history = Arrays.asList(
                new Transfer(NOW.minusSeconds(3600), 20_000.0),
                new Transfer(NOW.minusSeconds(1800), 15_000.01)
        );
        assertFalse(limits.allowed(15_000.0, history));
    }

    @Test
    void ignoresYesterdayTransfers() {
        Instant yesterday = ZonedDateTime.of(2026, 11, 14, 23, 59, 59, 0, KYIV).toInstant();
        List<Transfer> history = Collections.singletonList(new Transfer(yesterday, 45_000.0));
        assertTrue(limits.allowed(15_000.0, history));
    }

    @Test
    void rejectsZeroAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> limits.allowed(0.0, Collections.emptyList()));
    }

    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> limits.allowed(-100.0, Collections.emptyList()));
    }

    @Test
    void rejectsNullHistory() {
        assertThrows(IllegalArgumentException.class,
                () -> limits.allowed(1000.0, null));
    }

    @Test
    void countsTransferAtKyivMidnightAsToday() {
        Instant kyivMidnight = ZonedDateTime.of(2026, 11, 15, 0, 0, 0, 0, KYIV).toInstant();
        List<Transfer> history = Collections.singletonList(new Transfer(kyivMidnight, 40_000.0));
        assertFalse(limits.allowed(10_000.01, history));
    }
}
