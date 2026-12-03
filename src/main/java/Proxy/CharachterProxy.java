package Proxy;

public class CharachterProxy implements Charachter{

    private Charachter charachter;

    @Override
    public void display() {
        if(charachter == null) {
            charachter = new RealCharachter();
        }

        charachter.display();
    }
}
