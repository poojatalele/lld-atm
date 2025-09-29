import java.time.format.DateTimeFormatter;
import java.util.List;

class ReceiptPrinter implements Printer {
    private boolean paperAvailable = true;

    @Override
    public void printReceipt(String content) {
        if (!paperAvailable) {
            throw new RuntimeException("No paper available");
        }
        System.out.println("=== RECEIPT ===");
        System.out.println(content);
        System.out.println("===============");
    }

    @Override
    public void printMiniStatement(List<Transaction> transactions) {
        if (!paperAvailable) {
            throw new RuntimeException("No paper available");
        }
        System.out.println("=== MINI STATEMENT ===");
        System.out.println("Last 10 transactions:");

        transactions.stream()
                .limit(10)
                .forEach(txn -> System.out.printf("%s | %s | %.2f | %.2f%n",
                        txn.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                        txn.getType(),
                        txn.getAmount(),
                        txn.getBalanceAfter()));
        System.out.println("======================");
    }

    @Override
    public boolean isPaperAvailable() {
        return paperAvailable;
    }
}