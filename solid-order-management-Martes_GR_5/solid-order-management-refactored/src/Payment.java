public interface Payment {
    // Contract: for a non-negative order amount, return the amount collected immediately (in cents).
    long pay(long amountCents);
}
