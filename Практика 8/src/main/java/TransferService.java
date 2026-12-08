public class TransferService {
    private final AccountRepository accountRepository;
    private final AuditLog auditLog;

    public TransferService(AccountRepository accountRepository, AuditLog auditLog) {
        this.accountRepository = accountRepository;
        this.auditLog = auditLog;
    }

    public double transfer(String accountId, double amount) {
        double balance = accountRepository.getBalance(accountId);
        double fee = Transfer.fee(amount);
        if (balance < amount + fee) {
            throw new IllegalArgumentException("Недостатньо коштів на рахунку");
        }
        auditLog.log("Переказ " + amount + " з рахунку " + accountId + ", комісія " + fee);
        return fee;
    }
}
