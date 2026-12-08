public class InvoiceGenerator {
    public String generate(Order order, long finalAmountCents, long collectedCents) {
        return "INVOICE " + order.getId() + " | total cents=" + finalAmountCents
                + " | collected cents=" + collectedCents;
    }
}
