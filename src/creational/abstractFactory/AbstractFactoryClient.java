package creational.abstractFactory;

public class AbstractFactoryClient {
    public static void main(String[] args) {
        AbstractFactory macFactory = new MacFactoryImpl();
        macFactory.display();

        AbstractFactory windowsFactory = new WindowsFactoryImpl();
        windowsFactory.display();
    }
}
