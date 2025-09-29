abstract class BaseATMState implements ATMStateInterface {
    @Override
    public void insertCard(ATMContext context, Card card) {
        System.out.println("Invalid operation in current state");
    }

    @Override
    public void enterPin(ATMContext context, String pin) {
        System.out.println("Invalid operation in current state");
    }

    @Override
    public void selectTransaction(ATMContext context, TransactionType type, double amount) {
        System.out.println("Invalid operation in current state");
    }

    @Override
    public void dispenseCash(ATMContext context) {
        System.out.println("Invalid operation in current state");
    }

    @Override
    public void printReceipt(ATMContext context) {
        System.out.println("Invalid operation in current state");
    }

    @Override
    public void ejectCard(ATMContext context) {
        System.out.println("Ejecting card...");
        context.setState(new IdleState());
    }

    @Override
    public void cancel(ATMContext context) {
        System.out.println("Transaction cancelled");
        ejectCard(context);
    }
}