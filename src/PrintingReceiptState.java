class PrintingReceiptState extends BaseATMState {
    @Override
    public void printReceipt(ATMContext context) {
        try {
            if (context.getCurrentTransaction() == TransactionType.MINI_STATEMENT) {
                context.getPrinter().printMiniStatement(context.getMiniStatementTransactions());
            } else if (context.getReceiptContent() != null) {
                context.getPrinter().printReceipt(context.getReceiptContent());
            }
            System.out.println("Would you like another transaction? (Ejecting card...)");
            ejectCard(context);
        } catch (Exception e) {
            System.out.println("Printing error: " + e.getMessage());
            ejectCard(context);
        }
    }
}