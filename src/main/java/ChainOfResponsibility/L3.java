package ChainOfResponsibility;

public class L3 implements TechSupportLine{

    private TechSupportLine next;

    @Override
    public void setNext(TechSupportLine techSupportLine) {
        this.next = techSupportLine;
    }

    @Override
    public void doSupport(Responsobilities responsobilities) {
        if (Responsobilities.INTERNET == responsobilities)
            System.out.println("Говорит инженер 3 линии. Настроили интернет!");
        else
            System.out.println("Не удалось обработать обращение");
    }
}
