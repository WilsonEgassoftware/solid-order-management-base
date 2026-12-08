public class DeferredPayment implements Payment {
    // Deferred orders collect nothing immediately; full amount remains pending.
    @Override
    public long pay(long amountCents) {
        return 0;
    }
}
