package structural.flyweight;

public class TreeType implements ITreeModel{
    private final String treeType;
    private final String colour;
    private final String name;


    public TreeType(String name, String treeType, String colour) {
        this.treeType = treeType;
        this.colour = colour;
        this.name = name;
    }


    @Override
    public void display(int x, int y, int z) {
        System.out.println("Displaying tree: " + this.name + " " + this.treeType + ", " + this.colour + " at " + x + " " + y + " " + z);
    }
}
