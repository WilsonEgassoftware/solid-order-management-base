public class PremiumDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(String customerType) {
        return "PREMIUM".equals(customerType);
    }

    @Override
    public int discountPercentage() {
        return 10;
    }
}
