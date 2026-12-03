package ChainOfResponsibility;

public class L1  implements TechSupportLine{

    private TechSupportLine next;

    @Override
    public void setNext(TechSupportLine techSupportLine) {
        this.next = techSupportLine;
    }

    @Override
    public void doSupport(Responsobilities responsobilities) {
        if (responsobilities == Responsobilities.CONSULTING) {
            System.out.println("Консультируем бла-бла-бла");
        } else if (next != null) {
            System.out.println("Извините, техподдержка 1 линии не занимается данным вопросом. Перенаправляем на 2 линию.");
            next.doSupport(responsobilities);
        } else {
            throw new NullPointerException("Извините ничем не можем вам помочь)");
        }
    }
}
