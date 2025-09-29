import java.util.List;

class ATMContext {
    private ATMStateInterface currentState;
    private Card currentCard;
    private BankService bankService;
    private CardReader cardReader;
    private PinInputInterface pinInterface;
    private CashDispenser cashDispenser;
    private Printer printer;

    private TransactionType currentTransaction;
    private double transactionAmount;
    private String receiptContent;
    private List<Transaction> miniStatementTransactions;
    private int pinAttempts = 0;

    public ATMContext(BankService bankService, CardReader cardReader,
                      PinInputInterface pinInterface, CashDispenser cashDispenser, Printer printer) {
        this.currentState = new IdleState();
        this.bankService = bankService;
        this.cardReader = cardReader;
        this.pinInterface = pinInterface;
        this.cashDispenser = cashDispenser;
        this.printer = printer;
    }
    public void setState(ATMStateInterface state) {
        this.currentState = state;
    }

    public ATMStateInterface getCurrentState() {
        return currentState;
    }

    public void insertCard(Card card) {
        currentState.insertCard(this, card);
    }

    public void enterPin(String pin) {
        currentState.enterPin(this, pin);
    }

    public void selectTransaction(TransactionType type, double amount) {
        currentState.selectTransaction(this, type, amount);
    }

    public void dispenseCash() {
        currentState.dispenseCash(this);
    }

    public void printReceipt() {
        currentState.printReceipt(this);
    }

    public void ejectCard() {
        currentState.ejectCard(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public Card getCurrentCard() { return currentCard; }
    public void setCurrentCard(Card card) { this.currentCard = card; }

    public BankService getBankService() { return bankService; }
    public CardReader getCardReader() { return cardReader; }
    public PinInputInterface getPinInterface() { return pinInterface; }
    public CashDispenser getCashDispenser() { return cashDispenser; }
    public Printer getPrinter() { return printer; }

    public TransactionType getCurrentTransaction() { return currentTransaction; }
    public void setCurrentTransaction(TransactionType type) { this.currentTransaction = type; }

    public double getTransactionAmount() { return transactionAmount; }
    public void setTransactionAmount(double amount) { this.transactionAmount = amount; }

    public String getReceiptContent() { return receiptContent; }
    public void setReceiptContent(String content) { this.receiptContent = content; }

    public List<Transaction> getMiniStatementTransactions() { return miniStatementTransactions; }
    public void setMiniStatementTransactions(List<Transaction> transactions) {
        this.miniStatementTransactions = transactions;
    }

    public int getPinAttempts() { return pinAttempts; }
    public void incrementPinAttempts() { this.pinAttempts++; }
    public void resetPinAttempts() { this.pinAttempts = 0; }
}