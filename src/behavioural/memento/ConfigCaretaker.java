package behavioural.memento;

import java.util.ArrayList;
import java.util.List;

public class ConfigCaretaker {
    List<ConfigMemento> configMementoList = new ArrayList<>();

    public void saveMemento(ConfigMemento configMemento) {
        System.out.println("Saving config memento");
        configMementoList.add(configMemento);
    }

    public void undo(ApplicationConfiguration applicationConfiguration) {
        System.out.println("Undoing config memento");
        if (configMementoList.isEmpty()) {
            return;
        }
        ConfigMemento configMemento = configMementoList.get(configMementoList.size() - 1);
        configMementoList.remove(configMemento);
        applicationConfiguration.restoreMemento(configMemento);
    }
}
