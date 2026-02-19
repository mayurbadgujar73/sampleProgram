package SamplePrograms.Java17Features.SealedClass;

public final class OnlineWallet extends paymentMethod {
    @Override
    public void processPayment(paymentMethod payment) {
        System.out.println("Payment done via Online Wallet");
    }
}
