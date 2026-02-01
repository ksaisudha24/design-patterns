package structural.adapter;

public class Adapter implements INewLogger {
    private final OldLogger oldLogger;

    public Adapter(OldLogger oldLogger) {
        this.oldLogger = oldLogger;
    }

    @Override
    public void logNew(String statement) {
        this.oldLogger.log(statement);
    }
}
