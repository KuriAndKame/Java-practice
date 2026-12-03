package ChainOfResponsibility;

public interface TechSupportLine {
    void setNext(TechSupportLine techSupportLine);
    void doSupport(Responsobilities responsobilities);
}
