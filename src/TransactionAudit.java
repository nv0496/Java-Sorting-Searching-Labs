import java.util.ArrayList;
import java.util.List;

/**
 * Problem 1: Transaction Fee Sorting for Audit Compliance
 * Supports Bubble Sort for small batches, Insertion Sort for medium batches,
 * flags high-fee outliers (> $50), and ensures stable sorting.
 */
public class TransactionFeeAudit {

    // =======================
    // Transaction class
    // =======================
    static class Transaction {
        String id;
        double fee;
        String timestamp; // Use HH:mm for simplicity

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    // =======================
    // Bubble Sort by fee
    // =======================
    public static void bubbleSort(List<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0, swaps = 0;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    // swap
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            passes++;
            if (!swapped) break; // early termination if already sorted
        }
        System.out.println("BubbleSort (fees): " + transactions + " // " + passes + " passes, " + swaps + " swaps");
    }

    // =======================
    // Insertion Sort by fee + timestamp
    // =======================
    public static void insertionSort(List<Transaction> transactions) {
        for (int i = 1; i < transactions.size(); i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            while (j >= 0) {
                // Compare fee first, then timestamp if fees are equal
                boolean shouldShift = false;
                if (key.fee < transactions.get(j).fee) {
                    shouldShift = true;
                } else if (key.fee == transactions.get(j).fee) {
                    if (key.timestamp.compareTo(transactions.get(j).timestamp) < 0) {
                        shouldShift = true;
                    }
                }
                if (shouldShift) {
                    transactions.set(j + 1, transactions.get(j));
                    j--;
                } else {
                    break;
                }
            }
            transactions.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + transactions);
    }

    // =======================
    // Flag high-fee outliers
    // =======================
    public static void flagHighFee(List<Transaction> transactions) {
        List<Transaction> highFee = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                highFee.add(t);
            }
        }
        System.out.println("High-fee outliers: " + (highFee.isEmpty() ? "none" : highFee));
    }

    // =======================
    // Main method
    // =======================
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        transactions.add(new Transaction("id4", 55.0, "11:00")); // high-fee outlier

        // Bubble Sort for small batches <=100
        bubbleSort(new ArrayList<>(transactions));

        // Insertion Sort for medium batches 100-1000
        insertionSort(new ArrayList<>(transactions));

        // Flag high-fee transactions
        flagHighFee(transactions);
    }
}