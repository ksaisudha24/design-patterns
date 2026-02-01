package structural.adapter;

public class OldLoggerImpl implements OldLogger {
    @Override
    public void log(String statement) {
        System.out.println("Logging statement: " + statement);
    }
}
