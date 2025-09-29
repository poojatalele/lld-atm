import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

class DispensingCashState extends BaseATMState {
    @Override
    public void dispenseCash(ATMContext context) {
        try {
            Map<Integer, Integer> dispensed = context.getCashDispenser().dispenseCash(context.getTransactionAmount());
            System.out.println("Cash dispensed:");
            dispensed.forEach((denom, count) ->
                    System.out.println(count + " notes of $" + denom));

            StringBuilder receipt = new StringBuilder();
            receipt.append("Transaction: Withdrawal\n");
            receipt.append("Amount: $").append(context.getTransactionAmount()).append("\n");
            receipt.append("Date: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append("\n");

            Account account = context.getBankService().getAccount(context.getCurrentCard().getCardNumber());
            receipt.append("Balance: $").append(account.getBalance());

            context.setReceiptContent(receipt.toString());
            context.setState(new PrintingReceiptState());
        } catch (Exception e) {
            System.out.println("Error dispensing cash: " + e.getMessage());
            context.setState(new AuthenticatedState());
        }
    }
}