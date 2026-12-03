package Decorator;

public class Demo {
    public static void main(String[] args){
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SyrupDecorator(coffee);

        IO.println(coffee.getDescription());
        IO.println(coffee.getCost());

    }
}
