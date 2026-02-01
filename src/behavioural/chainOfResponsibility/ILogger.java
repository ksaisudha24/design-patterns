package behavioural.chainOfResponsibility;

public abstract class ILogger {

    ILogger nextLogger;
    int level;

    public ILogger(int level, ILogger nextLogger) {
        this.level = level;
        this.nextLogger = nextLogger;
    }

    public boolean hasNext() {
        return nextLogger != null;
    }

    abstract void log(String statement, int level);
}
