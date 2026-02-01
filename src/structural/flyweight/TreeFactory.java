package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeFactory {
    private static final Map<String, ITreeModel> trees = new HashMap<>();

    public static ITreeModel getTree(String name, String colour, String treeType) {
        String key = name + "_" + colour;
        if (!trees.containsKey(key)) {
            trees.put(key, new TreeType(name, treeType, colour));
        }
        return trees.get(key);
    }
}
