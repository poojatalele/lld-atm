import java.util.UUID;

class AuthenticatedState extends BaseATMState {
    @Override
    public void selectTransaction(ATMContext context, TransactionType type, double amount) {
        context.setCurrentTransaction(type);
        context.setTransactionAmount(amount);

        switch (type) {
            case WITHDRAWAL:
                if (processWithdrawal(context, amount)) {
                    context.setState(new DispensingCashState());
                } else {
                    context.setState(new AuthenticatedState());
                }
                break;
            case DEPOSIT:
                processDeposit(context, amount);
                context.setState(new PrintingReceiptState());
                break;
            case BALANCE_INQUIRY:
                processBalanceInquiry(context);
                context.setState(new PrintingReceiptState());
                break;
            case PIN_CHANGE:
                processPinChange(context);
                context.setState(new PrintingReceiptState());
                break;
            case MINI_STATEMENT:
                processMiniStatement(context);
                context.setState(new PrintingReceiptState());
                break;
        }
    }

    private boolean processWithdrawal(ATMContext context, double amount) {
        Account account = context.getBankService().getAccount(context.getCurrentCard().getCardNumber());

        if (account.getBalance() < amount) {
            System.out.println("Insufficient balance");
            return false;
        }

        if (!context.getCashDispenser().hasSufficientCash(amount)) {
            System.out.println("ATM has insufficient cash");
            return false;
        }

        account.setBalance(account.getBalance() - amount);
        account.addTransaction(new Transaction(
                UUID.randomUUID().toString(),
                TransactionType.WITHDRAWAL,
                amount,
                context.getCurrentCard().getCardNumber(),
                account.getBalance()
        ));
        context.getBankService().updateAccount(account);
        return true;
    }

    private void processDeposit(ATMContext context, double amount) {
        System.out.println("Please insert cash into the deposit slot");
        context.getBankService().deposit(context.getCurrentCard().getCardNumber(), amount);
        System.out.println("Deposit successful");
    }

    private void processBalanceInquiry(ATMContext context) {
        Account account = context.getBankService().getAccount(context.getCurrentCard().getCardNumber());
        context.setReceiptContent("Balance Inquiry\nCurrent Balance: $" + account.getBalance());
    }

    private void processPinChange(ATMContext context) {
        System.out.println("PIN change feature - would prompt for new PIN");
        context.setReceiptContent("PIN Changed Successfully");
    }

    private void processMiniStatement(ATMContext context) {
        Account account = context.getBankService().getAccount(context.getCurrentCard().getCardNumber());
        context.setMiniStatementTransactions(account.getTransactions());
    }
}