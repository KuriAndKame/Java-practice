package Strategy;

public class Demo {
    public static void main(String[] args) {
        Hero hero = new Hero(new BowAttack());
        hero.performAttack();

        hero.setAttackStrategy(new MagicAttack());
        hero.performAttack();

        hero.setAttackStrategy(new SwordAttack());
        hero.performAttack();

    }
}
