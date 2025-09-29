interface BankService {
    boolean validateCard(Card card);
    boolean validatePin(String cardNumber, String pin);
    Account getAccount(String cardNumber);
    boolean updateAccount(Account account);
    boolean changePin(String cardNumber, String oldPin, String newPin);
    boolean deposit(String cardNumber, double amount);
}
