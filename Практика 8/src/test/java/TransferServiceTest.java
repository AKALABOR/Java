import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private AuditLog auditLog;

    @InjectMocks
    private TransferService transferService;

    @Test
    void transferShouldCalculateFeeAndWriteAuditLog() {
        when(accountRepository.getBalance("UA-1")).thenReturn(5000.0);

        double fee = transferService.transfer("UA-1", 2000.0);

        assertEquals(10.0, fee, 0.001);
        verify(auditLog).log(anyString());
    }
}
