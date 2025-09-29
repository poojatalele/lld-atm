import java.util.Scanner;

class ATMSystem {
    private ATMContext context;

    public ATMSystem() {
        BankService bankService = new GenericBankService();
        CardReader cardReader = new PhysicalCardReader();
        PinInputInterface pinInterface = new DigitalPinInterfac();
        CashDispenser cashDispenser = new OptimizedCashDispenser();
        Printer printer = new ReceiptPrinter();

        this.context = new ATMContext(bankService, cardReader, pinInterface,
                cashDispenser, printer);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ATM System Started. Please insert your card.");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Insert Card");
            System.out.println("2. Enter PIN");
            System.out.println("3. Withdraw Cash");
            System.out.println("4. Deposit Cash");
            System.out.println("5. Check Balance");
            System.out.println("6. Change PIN");
            System.out.println("7. Mini Statement");
            System.out.println("8. Dispense Cash (after withdrawal)");
            System.out.println("9. Print Receipt");
            System.out.println("10. Cancel/Eject Card");
            System.out.println("0. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        Card card = context.getCardReader().readCard();
                        context.insertCard(card);
                        break;
                    case 2:
                        String pin = context.getPinInterface().readPin();
                        context.enterPin(pin);
                        break;
                    case 3:
                        System.out.print("Enter withdrawal amount: $");
                        double withdrawAmount = scanner.nextDouble();
                        context.selectTransaction(TransactionType.WITHDRAWAL, withdrawAmount);
                        break;
                    case 4:
                        System.out.print("Enter deposit amount: $");
                        double depositAmount = scanner.nextDouble();
                        context.selectTransaction(TransactionType.DEPOSIT, depositAmount);
                        break;
                    case 5:
                        context.selectTransaction(TransactionType.BALANCE_INQUIRY, 0);
                        break;
                    case 6:
                        context.selectTransaction(TransactionType.PIN_CHANGE, 0);
                        break;
                    case 7:
                        context.selectTransaction(TransactionType.MINI_STATEMENT, 0);
                        break;
                    case 8:
                        context.dispenseCash();
                        break;
                    case 9:
                        context.printReceipt();
                        break;
                    case 10:
                        context.cancel();
                        break;
                    case 0:
                        System.out.println("Thank you for using ATM!");
                        return;
                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}