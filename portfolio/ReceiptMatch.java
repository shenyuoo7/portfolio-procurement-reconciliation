import java.util.*;

public class ReceiptMatch {
    record Line(String orderId, String orderItemSeqId) {}
    record Receipt(String receiptId, Line line, int accepted, int rejected) {}
    record Check(Line line, int ordered, int accepted, int invoiced) {}

    static List<Check> discrepancies(Map<Line,Integer> purchaseOrders, List<Receipt> receipts,
                                     Map<Line,Integer> invoices) {
        Map<String, Receipt> received = new HashMap<>();
        Map<Line, Integer> accepted = new HashMap<>();
        for (var receipt : receipts) {
            if (!purchaseOrders.containsKey(receipt.line()) || receipt.accepted() < 0 || receipt.rejected() < 0)
                throw new IllegalArgumentException("Invalid receipt " + receipt.receiptId());
            var prior = received.putIfAbsent(receipt.receiptId(), receipt);
            if (prior != null && !prior.equals(receipt))
                throw new IllegalArgumentException("Conflicting receipt " + receipt.receiptId());
            if (prior == null) accepted.merge(receipt.line(), receipt.accepted(), Math::addExact);
        }
        List<Check> result = new ArrayList<>();
        for (var entry : invoices.entrySet()) {
            var line = entry.getKey();
            int ordered = purchaseOrders.getOrDefault(line, 0);
            int receivedQty = accepted.getOrDefault(line, 0);
            int invoiced = entry.getValue();
            if (invoiced < 0) throw new IllegalArgumentException("Negative invoice line");
            if (invoiced > Math.min(ordered, receivedQty)) result.add(new Check(line, ordered, receivedQty, invoiced));
        }
        return result;
    }

    public static void main(String[] args) {
        var line = new Line("PO-100", "00001");
        var receipt = new Receipt("R-1", line, 7, 1);
        var rows = discrepancies(Map.of(line, 10), List.of(receipt, receipt), Map.of(line, 8));
        if (!rows.equals(List.of(new Check(line, 10, 7, 8)))) throw new AssertionError(rows);
        if (!discrepancies(Map.of(line, 10), List.of(receipt), Map.of(line, 7)).isEmpty())
            throw new AssertionError("Accepted invoice must pass");
        System.out.println(rows);
    }
}
