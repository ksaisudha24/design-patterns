package behavioural.visitor;

public interface IRoomVisitor {
    void visitStandardRoom(StandardRoom standardRoom);
    void visitDeluxeRoom(DeluxeRoom deluxeRoom);
    void visitSuiteRoom(SuiteRoom suiteRoom);
}
