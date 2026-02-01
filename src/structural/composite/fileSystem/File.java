package structural.composite.fileSystem;

public class File implements FileSystem {
    private final String name;
    public File(String name) {
        this.name = name;
    }

    @Override
    public void ls() {
        System.out.println("Printing file name: " + this.name);
    }
}
