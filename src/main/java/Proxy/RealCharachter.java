package Proxy;

public class RealCharachter implements Charachter {

    public RealCharachter(){
        IO.println("Загрузка персонажа...");
    }

    @Override
    public void display() {
        IO.println("Отображение персонажа!");
    }
}
