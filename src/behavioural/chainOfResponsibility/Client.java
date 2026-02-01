package behavioural.chainOfResponsibility;

public class Client {
    public static void main(String[] args) {
        ILogger errorLogger = new ErrorLogger(3, null);
        ILogger debugLogger = new DebugLogger(2, errorLogger);
        ILogger infoLogger = new InfoLogger(1, debugLogger);

        infoLogger.log("Hi!", 1);
        infoLogger.log("Debug statement", 2);
        infoLogger.log("Error!!", 3);
        infoLogger.log("Invalid", 4);
    }
}
