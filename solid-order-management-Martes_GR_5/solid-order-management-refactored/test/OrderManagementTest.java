import java.util.Arrays;
import java.util.Collections;

public class OrderManagementTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError(name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        // --- 8 Pruebas de regresion originales ---
        DiscountCalculator calculator = new DiscountCalculator();
        Order regular = new Order("T1", 10000, "REGULAR");
        Order premium = new Order("T2", 20000, "PREMIUM");
        check("Regular discount", calculator.finalAmount(regular) == 9500);
        check("Premium discount", calculator.finalAmount(premium) == 18000);
        check("No discount", calculator.finalAmount(new Order("T3", 10000, "OTHER")) == 10000);

        OrderService service = new OrderService();
        check("Immediate payment", service.processOrder(regular, new CreditCardPayment()) == 9500);
        check("Deferred payment", service.processOrder(premium, new DeferredPayment()) == 0);
        check("Stored regular order", service.findOrder("T1") == regular);
        check("Stored deferred order", service.findOrder("T2") == premium);
        check("Unknown order", service.findOrder("missing") == null);

        // --- Escenarios adicionales SOLID ---
        // 1. OCP: Descuento VIP del 20% (10000 -> 8000) y politica extensible sin modificar DiscountCalculator
        Order vip = new Order("T4", 10000, "VIP");
        check("VIP discount 20%", calculator.finalAmount(vip) == 8000);
        check("VIP immediate payment", service.processOrder(vip, new CreditCardPayment()) == 8000);

        DiscountPolicy corporatePolicy = new DiscountPolicy() {
            @Override
            public boolean appliesTo(String customerType) {
                return "CORPORATE".equals(customerType);
            }

            @Override
            public int discountPercentage() {
                return 15;
            }
        };
        DiscountCalculator extendedCalculator = new DiscountCalculator(
            Arrays.asList(new RegularDiscountPolicy(), new PremiumDiscountPolicy(), new VipDiscountPolicy(), corporatePolicy)
        );
        check("OCP custom policy extension", extendedCalculator.finalAmount(new Order("T5", 10000, "CORPORATE")) == 8500);

        // 2. SRP: Generacion de factura y notificacion aisladas y verificables
        InvoiceGenerator invoiceGen = new InvoiceGenerator();
        check("SRP invoice formatting",
            "INVOICE T1 | total cents=9500 | collected cents=9500".equals(invoiceGen.generate(regular, 9500, 9500)));

        final StringBuilder sentMessages = new StringBuilder();
        OrderNotifier customNotifier = new OrderNotifier(new EmailNotifier() {
            @Override
            public void sendEmail(String message) {
                sentMessages.append(message);
            }
        });
        customNotifier.notifyOrderConfirmed(regular);
        check("SRP & ISP email notification", "Order confirmed: T1".equals(sentMessages.toString()));

        // 3. LSP: Sustitucion polimorfica de Payment sin condicionales por tipo
        Payment immediate = new CreditCardPayment();
        Payment deferred = new DeferredPayment();
        check("LSP CreditCardPayment contract", immediate.pay(8000) == 8000);
        check("LSP DeferredPayment contract", deferred.pay(8000) == 0);

        // 4. DIP: Sustitucion de OrderRepository sin alterar OrderService
        InMemoryAuditOrderRepository auditRepo = new InMemoryAuditOrderRepository();
        OrderService serviceWithAltRepo = new OrderService(
            auditRepo,
            new DiscountCalculator(),
            new InvoiceGenerator(),
            new OrderNotifier(new EmailNotification())
        );
        Order altOrder = new Order("T6", 10000, "VIP");
        check("DIP alternative repo process", serviceWithAltRepo.processOrder(altOrder, new CreditCardPayment()) == 8000);
        check("DIP alternative repo find", serviceWithAltRepo.findOrder("T6") == altOrder);
        check("DIP alternative repo unknown", serviceWithAltRepo.findOrder("nonexistent") == null);
        check("DIP alternative repo audit log", Collections.singletonList("SAVED:T6").equals(auditRepo.getAuditLog()));

        System.out.println("Passed: " + passed);
    }
}
