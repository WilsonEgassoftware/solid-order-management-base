public class VipDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(String customerType) {
        return "VIP".equals(customerType);
    }

    @Override
    public int discountPercentage() {
        return 20;
    }
}
