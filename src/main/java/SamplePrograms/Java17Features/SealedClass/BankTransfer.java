package SamplePrograms.Java17Features.SealedClass;

public final class BankTransfer extends paymentMethod {
    @Override
    public void processPayment(paymentMethod payment) {
        System.out.println("Payment done via Bank Transfer");
    }
}
