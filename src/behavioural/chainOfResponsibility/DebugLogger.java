package behavioural.chainOfResponsibility;

public class DebugLogger extends ILogger {
    public DebugLogger(int level, ILogger nextLogger) {
        super(level, nextLogger);
    }

    @Override
    public void log(String statement, int level) {
        if (this.level == level) {
            System.out.println("Debug level statement: " + statement);
        } else if (hasNext()) {
            nextLogger.log(statement, level);
        } else {
            System.out.println("Could not log statement");
        }
    }
}
