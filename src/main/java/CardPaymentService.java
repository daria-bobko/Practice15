public class CardPaymentService implements PaymentService{
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using card.");
    }
}
