package creational.abstractFactory;

public class WindowsTextBox implements TextBox {
    @Override
    public void render() {
        System.out.println("Rendering Windows Text Box");
    }
}
