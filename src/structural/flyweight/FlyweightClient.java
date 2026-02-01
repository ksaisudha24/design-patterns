package structural.flyweight;

public class FlyweightClient {
    public static void main(String[] args) {
        ITreeModel oakTree1 = TreeFactory.getTree("oak", "brown", "oakType");
        oakTree1.display(1, 2, 3);

        ITreeModel oakTree2 = TreeFactory.getTree("oak", "brown", "oakType");
        oakTree2.display(4, 5, 6);
    }
}
