package structural.proxy.lazyLoading;

public class Image {
    private final String fileName;

    public Image(String fileName) {
        this.fileName = fileName;
    }

    public void display() {
        System.out.println("Displaying image: " + this.fileName);
    }
}
