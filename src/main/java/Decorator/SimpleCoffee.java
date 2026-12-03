package Decorator;

public class SimpleCoffee implements Coffee{

    private int cost;

    public SimpleCoffee() {
        this.cost = 120;
    }

    @Override
    public String getDescription() {
        return "У вас черный кофе";
    }

    @Override
    public int getCost() {
        return cost;
    }
}
