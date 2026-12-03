package builder;

public class Demo {
    public static void main(String[] args){
        Director director = new Director();

        CharachterBuilder builder = new CharachterBuilder();

        director.constructorMipha(builder);

        Character character1 = builder.getResult();
        System.out.println(character1.getName());
        builder.reset();

        director.constryctorLink(builder);
        Character character2 = builder.getResult();
        System.out.println(character2.getName());
        System.out.println(character2.getIntelligence());
        builder.reset();

    }
}
