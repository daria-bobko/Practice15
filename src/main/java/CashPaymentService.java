public class CashPaymentService implements PaymentService {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " in cash.");
    }
}
