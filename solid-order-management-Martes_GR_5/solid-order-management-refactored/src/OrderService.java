public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoiceGenerator;
    private final OrderNotifier notifier;

    public OrderService() {
        this(
            new MemoryOrderRepository(),
            new DiscountCalculator(),
            new InvoiceGenerator(),
            new OrderNotifier(new EmailNotification())
        );
    }

    public OrderService(
            OrderRepository repository,
            DiscountCalculator discounts,
            InvoiceGenerator invoiceGenerator,
            OrderNotifier notifier) {
        this.repository = repository;
        this.discounts = discounts;
        this.invoiceGenerator = invoiceGenerator;
        this.notifier = notifier;
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoiceGenerator.generate(order, amount, collected));
        notifier.notifyOrderConfirmed(order);
        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}
