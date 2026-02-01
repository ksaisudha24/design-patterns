package behavioural.memento;

// Originator
public class ApplicationConfiguration {
    int height;
    int width;

    public ApplicationConfiguration(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public ConfigMemento createMemento() {
        System.out.println("Creating new memento");
        return new ConfigMemento(height, width);
    }

    public void restoreMemento(ConfigMemento configMemento) {
        System.out.println("Restoring memento");
        this.height = configMemento.height;
        this.width = configMemento.width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}
