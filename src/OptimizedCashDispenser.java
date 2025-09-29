import java.util.*;

class OptimizedCashDispenser implements CashDispenser {
    private Map<Integer, Integer> denominations;

    public OptimizedCashDispenser() {
        this.denominations = new HashMap<>();
        denominations.put(2000, 50);
        denominations.put(500, 100);
        denominations.put(200, 50);
        denominations.put(100, 200);
    }

    @Override
    public Map<Integer, Integer> dispenseCash(double amount) {
        Map<Integer, Integer> dispensed = new HashMap<>();
        int remainingAmount = (int) amount;

        List<Integer> sortedDenoms = new ArrayList<>(denominations.keySet());
        sortedDenoms.sort(Collections.reverseOrder());

        for (int denom : sortedDenoms) {
            if (remainingAmount >= denom && denominations.get(denom) > 0) {
                int notesNeeded = Math.min(remainingAmount / denom, denominations.get(denom));
                if (notesNeeded > 0) {
                    dispensed.put(denom, notesNeeded);
                    denominations.put(denom, denominations.get(denom) - notesNeeded);
                    remainingAmount -= (notesNeeded * denom);
                }
            }
        }

        if (remainingAmount > 0) {
            throw new RuntimeException("Cannot dispense exact amount");
        }

        return dispensed;
    }

    @Override
    public boolean hasSufficientCash(double amount) {
        int remainingAmount = (int) amount;
        Map<Integer, Integer> tempDenoms = new HashMap<>(denominations);

        List<Integer> sortedDenoms = new ArrayList<>(tempDenoms.keySet());
        sortedDenoms.sort(Collections.reverseOrder());

        for (int denom : sortedDenoms) {
            if (remainingAmount >= denom && tempDenoms.get(denom) > 0) {
                int notesNeeded = Math.min(remainingAmount / denom, tempDenoms.get(denom));
                remainingAmount -= (notesNeeded * denom);
            }
        }

        return remainingAmount == 0;
    }

    @Override
    public void loadCash(Map<Integer, Integer> newDenominations) {
        newDenominations.forEach((denom, count) ->
                denominations.put(denom, denominations.getOrDefault(denom, 0) + count));
    }
}