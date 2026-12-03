package builder;

public interface Builder {
    void setName(String name);
    void setHealth(int health);
    void setStrength(int strength);
    void setAgility(int agility);
    void setIntelligence(int intelligence);
    void setWeapon(String weapon);
    void setArmor(String armor);
    void reset();
}
