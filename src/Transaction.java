import java.time.LocalDateTime;

class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private String cardNumber;
    private double balanceAfter;

    public Transaction(String transactionId, TransactionType type, double amount,
                       String cardNumber, double balanceAfter) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.cardNumber = cardNumber;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() { return transactionId; }
    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getCardNumber() { return cardNumber; }
    public double getBalanceAfter() { return balanceAfter; }
}