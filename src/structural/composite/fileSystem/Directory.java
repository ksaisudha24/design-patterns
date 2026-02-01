package structural.composite.fileSystem;

import java.util.List;

public class Directory implements FileSystem{
    private final String name;
    private final List<FileSystem> fileSystemList;
    public Directory(String name, List<FileSystem> fileSystemList) {
        this.name = name;
        this.fileSystemList = fileSystemList;
    }

    @Override
    public void ls() {
        System.out.println("Printing directory: " + this.name);
        for (FileSystem fileSystem : fileSystemList) {
            fileSystem.ls();
        }
    }
}
