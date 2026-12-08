import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DiscountCalculator {
    private final List<DiscountPolicy> policies;

    public DiscountCalculator() {
        this(Arrays.asList(
            new RegularDiscountPolicy(),
            new PremiumDiscountPolicy(),
            new VipDiscountPolicy()
        ));
    }

    public DiscountCalculator(List<DiscountPolicy> policies) {
        this.policies = policies == null
            ? Collections.emptyList()
            : Collections.unmodifiableList(policies);
    }

    public long finalAmount(Order order) {
        int percentage = 0;
        for (DiscountPolicy policy : policies) {
            if (policy.appliesTo(order.getCustomerType())) {
                percentage = policy.discountPercentage();
                break;
            }
        }
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
