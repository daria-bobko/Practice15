public class MainTask1 {

    public static void main(String[] args) {
        ClassInfoPrinter.print(Book.class);

        PaymentService cardPayment = ServiceFactory.create("CardPaymentService");
        cardPayment.pay(100.0);

        PaymentService cashPayment = ServiceFactory.create("CashPaymentService");
        cashPayment.pay(50.0);

        StepRunner.run(new SetupFlow());
    }

}
