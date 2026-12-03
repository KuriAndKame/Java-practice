package builder;

public class Character {
    private final String name;
    private final int health;
    private final int strength;
    private final int agility;
    private final int intelligence;
    private final String weapon;
    private final String armor;

    Character(String name, int health, int strength, int agility, int intelligence, String weapon, String armor) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.intelligence = intelligence;
        this.weapon = weapon;
        this.armor = armor;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getAgility() {
        return agility;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public String getWeapon() {
        return weapon;
    }

    public String getArmor() {
        return armor;
    }
}
