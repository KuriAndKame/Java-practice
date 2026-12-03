package adapter;

public class DollarsPayment implements PaymentProcessor {

    @Override
    public void pay(double amountInDollars) {
        System.out.println("Оплачено через MasterCard долларами: " + amountInDollars);
    }
}
