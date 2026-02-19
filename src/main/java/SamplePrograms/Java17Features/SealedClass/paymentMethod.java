package SamplePrograms.Java17Features.SealedClass;

public abstract sealed class paymentMethod permits CreditCard, BankTransfer, OnlineWallet {

    public abstract void processPayment(paymentMethod payment);

}
