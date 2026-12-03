package ChainOfResponsibility;

public class L2 implements TechSupportLine {

    private TechSupportLine next;

    @Override
    public void setNext(TechSupportLine techSupportLine) {
        this.next = techSupportLine;
    }

    @Override
    public void doSupport(Responsobilities responsobilities) {
        if (responsobilities == Responsobilities.HARDWARE) {
            System.out.println("Оказываем вам помощь по вашему железу");
        } else if (responsobilities == Responsobilities.SOFTWARE) {
            System.out.println("Оказываем вам помощь по вашим прогам");
        } else if (responsobilities == Responsobilities.INTERNET) {
            System.out.println("Извините, настройкой интернета занимается ведущий инженер. Перенаправили на 3 линию.");
            next.doSupport(responsobilities);
        } else {
            System.out.println("Не удалось обработать обращение");
        }
    }
}
