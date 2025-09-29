import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

class GenericBankService implements BankService {
    private Map<String, Account> accounts;

    public GenericBankService() {
        this.accounts = new HashMap<>();
        accounts.put("1234-5678-9012-3456", new Account("ACC001", "1234", 50000.0));
        accounts.put("9876-5432-1098-7654", new Account("ACC002", "5678", 25000.0));
    }

    @Override
    public boolean validateCard(Card card) {
        return accounts.containsKey(card.getCardNumber()) && !card.isBlocked();
    }

    @Override
    public boolean validatePin(String cardNumber, String pin) {
        Account account = accounts.get(cardNumber);
        return account != null && account.getPin().equals(pin);
    }

    @Override
    public Account getAccount(String cardNumber) {
        return accounts.get(cardNumber);
    }

    @Override
    public boolean updateAccount(Account account) {
        accounts.put(findCardNumberForAccount(account.getAccountNumber()), account);
        return true;
    }

    @Override
    public boolean changePin(String cardNumber, String oldPin, String newPin) {
        Account account = accounts.get(cardNumber);
        if (account != null && account.getPin().equals(oldPin)) {
            account.setPin(newPin);
            return true;
        }
        return false;
    }

    @Override
    public boolean deposit(String cardNumber, double amount) {
        Account account = accounts.get(cardNumber);
        if (account != null) {
            account.setBalance(account.getBalance() + amount);
            account.addTransaction(new Transaction(
                    UUID.randomUUID().toString(),
                    TransactionType.DEPOSIT,
                    amount,
                    cardNumber,
                    account.getBalance()
            ));
            return true;
        }
        return false;
    }

    private String findCardNumberForAccount(String accountNumber) {
        return accounts.entrySet().stream()
                .filter(entry -> entry.getValue().getAccountNumber().equals(accountNumber))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }
}