import java.util.Map;

interface CashDispenser {
    Map<Integer, Integer> dispenseCash(double amount);
    boolean hasSufficientCash(double amount);
    void loadCash(Map<Integer, Integer> denominations);
}