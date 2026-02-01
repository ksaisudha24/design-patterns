package behavioural.memento;

// Memento
public class ConfigMemento {
    int height;
    int width;

    public ConfigMemento(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    @Override
    public String toString() {
        return "ConfigMemento{" +
                "height=" + height +
                ", width=" + width +
                '}';
    }
}
