public class DiscountService {

    public double applyDiscount(double amount) {
        if (amount > 1000) return amount * 0.9;
        if (amount > 500) return amount * 0.95;
        return amount;
    }
}