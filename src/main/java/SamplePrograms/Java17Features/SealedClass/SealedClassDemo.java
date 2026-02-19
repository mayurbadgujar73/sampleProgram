package SamplePrograms.Java17Features.SealedClass;

public class SealedClassDemo {

    public static void handlePayment(paymentMethod payment)
    {
        switch (payment) {
            case OnlineWallet ol -> ol.processPayment(payment);
            case BankTransfer bt -> bt.processPayment(payment);
            case CreditCard cc -> cc.processPayment(payment);
        };
    }


    public static void main(String[] args) {
        paymentMethod p = new BankTransfer();
        p.processPayment(p);
        paymentMethod p1 = new OnlineWallet();
        p1.processPayment(p1);
        paymentMethod p3 = new CreditCard();
        p3.processPayment(p3);
    }
}
