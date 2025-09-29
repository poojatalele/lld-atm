interface ATMStateInterface {
    void insertCard(ATMContext context, Card card);
    void enterPin(ATMContext context, String pin);
    void selectTransaction(ATMContext context, TransactionType type, double amount);
    void dispenseCash(ATMContext context);
    void printReceipt(ATMContext context);
    void ejectCard(ATMContext context);
    void cancel(ATMContext context);
}