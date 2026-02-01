package behavioural.memento;

public class MementoClient {
    public static void main(String[] args) {
        ApplicationConfiguration applicationConfiguration = new ApplicationConfiguration(2, 3);
        ConfigMemento configMemento = applicationConfiguration.createMemento();
        ConfigCaretaker configCaretaker = new ConfigCaretaker();
        configCaretaker.saveMemento(configMemento);

        applicationConfiguration.setHeight(4);
        applicationConfiguration.setWidth(5);
        ConfigMemento configMemento1 = applicationConfiguration.createMemento();
        configCaretaker.saveMemento(configMemento1);

        applicationConfiguration.setHeight(6);
        applicationConfiguration.setWidth(7);

        configCaretaker.undo(applicationConfiguration);
    }
}
