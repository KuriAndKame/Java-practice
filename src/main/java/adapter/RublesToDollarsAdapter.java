package adapter;

public class RublesToDollarsAdapter implements PaymentProcessor {
    private RubelsPayment rubelsPayment;
    private double exchange = 80.0;

    public RublesToDollarsAdapter(RubelsPayment rubelsPayment) {
        this.rubelsPayment = rubelsPayment;
    }


    @Override
    public void pay(double amount) {

        double amountInRubels = amount * exchange;
        rubelsPayment.payInRubles(amountInRubels);
    }
}
