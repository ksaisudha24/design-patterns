package behavioural.interpreter;

import java.util.HashMap;
import java.util.Map;

public class Context {

    private final Map<Character, Integer> context = new HashMap<>();

    public void addToContext(Character ch, Integer val) {
        this.context.put(ch, val);
    }

    public Map<Character, Integer> getContext() {
        return context;
    }
}
