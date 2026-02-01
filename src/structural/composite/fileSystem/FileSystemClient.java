package structural.composite.fileSystem;

import java.util.ArrayList;
import java.util.List;

public class FileSystemClient {
    public static void main(String[] args) {
        FileSystem file1 = new File("File1");
        FileSystem file2 = new File("File2");
        FileSystem file3 = new File("File3");
        List<FileSystem> fileSystemList1 = new ArrayList<>();
        fileSystemList1.add(file1);
        fileSystemList1.add(file2);

        FileSystem directory1 = new Directory("Dir1", fileSystemList1);

        List<FileSystem> fileSystemList2 = new ArrayList<>();
        fileSystemList2.add(directory1);
        fileSystemList2.add(file3);

        FileSystem directory2 = new Directory("Dir2", fileSystemList2);

        directory2.ls();
    }
}
