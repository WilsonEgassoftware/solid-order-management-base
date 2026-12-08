public class RegularDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(String customerType) {
        return "REGULAR".equals(customerType);
    }

    @Override
    public int discountPercentage() {
        return 5;
    }
}
