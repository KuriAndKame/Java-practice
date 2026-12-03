package Strategy;

public class Hero {

    private AttackStrategy attackStrategy;

    public Hero(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public void setAttackStrategy(AttackStrategy attackStrategy){
        this.attackStrategy = attackStrategy;
    }

    public void performAttack(){
        attackStrategy.attack();
    }
}
