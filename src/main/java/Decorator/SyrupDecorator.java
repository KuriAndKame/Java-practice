package Decorator;

public class SyrupDecorator extends  CoffeeDecorator{

    public SyrupDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription(){
        return super.getDescription() + " с сиропом";
    }

    @Override
    public int getCost(){
        return super.getCost() + 30;
    }
}
