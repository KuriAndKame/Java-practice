package Decorator;

public class CoffeeDecorator implements Coffee{

    private Coffee wrapee;

    CoffeeDecorator(Coffee coffee){
        this.wrapee = coffee;
    }

    @Override
    public String getDescription() {
        return wrapee.getDescription();
    }

    @Override
    public int getCost() {
        return wrapee.getCost();
    }
}
