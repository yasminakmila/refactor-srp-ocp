public class BankTransferPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Bank Transfer: " + amount);
    }
}