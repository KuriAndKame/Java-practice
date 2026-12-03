package adapter;

public class Demo {
    public static void main(String[] args) {


        PaymentProcessor paymentProcessor  = new RublesToDollarsAdapter(new RubelsPayment());
        paymentProcessor.pay(13.77);
    }
}
