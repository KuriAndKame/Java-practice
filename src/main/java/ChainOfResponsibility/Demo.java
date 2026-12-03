package ChainOfResponsibility;

public class Demo {
    public static void main(String[] args) {
        TechSupportLine L1 = new L1();
        TechSupportLine L2 = new L2();
        TechSupportLine L3 = new L3();

        L1.setNext(L2);
        L2.setNext(L3);

        L1.doSupport(Responsobilities.INTERNET);
        IO.println();
        L1.doSupport(Responsobilities.SOFTWARE);
        IO.println();
        L1.doSupport(Responsobilities.HARDWARE);
        IO.println();
        L1.doSupport(Responsobilities.CONSULTING);
    }
}
