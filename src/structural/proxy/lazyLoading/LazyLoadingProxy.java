package structural.proxy.lazyLoading;

public class LazyLoadingProxy {
    private final String fileName;
    private Image image;

    public LazyLoadingProxy(String fileName) {
        this.fileName = fileName;
    }

    public void display() {
        if (image == null) {
            image = new Image(fileName);
        }
        image.display();
    }
}
