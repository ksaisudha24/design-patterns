package structural.adapter;

public class AdapterClient {
    public static void main(String[] args) {
        OldLogger oldLogger = new OldLoggerImpl();
        Adapter adapter = new Adapter(oldLogger);
        adapter.logNew("Log statement");
    }
}
