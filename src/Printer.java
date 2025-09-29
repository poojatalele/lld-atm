import java.util.List;

interface Printer {
    void printReceipt(String content);
    void printMiniStatement(List<Transaction> transactions);
    boolean isPaperAvailable();
}