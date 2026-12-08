public class OrderNotifier {
    private final EmailNotifier emailNotifier;

    public OrderNotifier(EmailNotifier emailNotifier) {
        this.emailNotifier = emailNotifier;
    }

    public void notifyOrderConfirmed(Order order) {
        emailNotifier.sendEmail("Order confirmed: " + order.getId());
    }
}
