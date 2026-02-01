package creational.abstractFactory;

public abstract class AbstractFactory {
    public abstract Button createButton();
    public abstract TextBox createTextBox();

    public void display() {
        System.out.println("Displaying");
        Button button = createButton();
        TextBox textBox = createTextBox();
        button.render();
        textBox.render();
    }
}
