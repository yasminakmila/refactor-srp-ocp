public class PaymentProcessor {

    private DiscountService discountService = new DiscountService();
    private ReceiptService receiptService = new ReceiptService();
    private TransactionLogger logger = new TransactionLogger();

    public void process(PaymentMethod method, double amount, String email) {

        double finalAmount = discountService.applyDiscount(amount);

        method.pay(finalAmount);

        logger.log(method.getClass().getSimpleName(), finalAmount);

        receiptService.sendReceipt(email, finalAmount);
    }
}