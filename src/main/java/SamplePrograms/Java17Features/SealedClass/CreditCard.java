package SamplePrograms.Java17Features.SealedClass;

public final class CreditCard extends paymentMethod {
    @Override
    public void processPayment(paymentMethod payment) {
        System.out.println("Payment done via Credit Card");
    }
}
