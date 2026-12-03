package builder;

public class Director {

    public void constructorMipha(Builder builder){
        builder.setAgility(100);
        builder.setArmor("Water armor");
        builder.setHealth(100);
        builder.setIntelligence(100);
        builder.setName("Mipha");
        builder.setStrength(100);
        builder.setWeapon("Water");

    }

    public void constryctorLink(Builder builder){
        builder.setAgility(100);
        builder.setArmor("Hylian shield");
        builder.setHealth(100);

        builder.setName("Link");
        builder.setStrength(100);
        builder.setWeapon("Master sword");
    }
}
