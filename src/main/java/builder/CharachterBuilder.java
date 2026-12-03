package builder;

public class CharachterBuilder implements Builder{

    private String name;
    private int health;
    private int strength;
    private int agility;
    private int intelligence;
    private String weapon;
    private String armor;

    public Character getResult(){
        if (name == null || name.isBlank()) {
            throw new IllegalStateException("Name is required");
        }

        if (health <= 0) {
            throw new IllegalStateException("Health must be positive");
        }

        if (strength < 0 || agility < 0 || intelligence < 0) {
            throw new IllegalStateException("Characteristics cannot be negative");
        }
        return new Character(name, health, strength, agility, intelligence, weapon, armor);
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setHealth(int health) {
        this.health = health;
    }

    @Override
    public void setStrength(int strength) {
        this.strength = strength;
    }

    @Override
    public void setAgility(int agility) {
        this.agility = agility;
    }

    @Override
    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    @Override
    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    @Override
    public void setArmor(String armor) {
        this.armor = armor;
    }

    @Override
    public void reset() {
        name = null;
        health = 0;
        strength = 0;
        agility = 0;
        intelligence = 0;
        weapon = null;
        armor = null;
    }

}
