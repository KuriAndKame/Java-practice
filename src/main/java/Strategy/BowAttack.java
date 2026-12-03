package Strategy;

public class BowAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("Атака луком!!! Пиу-пиу!!!");
    }
}
