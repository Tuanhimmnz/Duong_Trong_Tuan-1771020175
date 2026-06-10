public class FixedDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return Math.max(0.0, amount - 50.0);
    }
}
