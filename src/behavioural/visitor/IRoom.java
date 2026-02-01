package behavioural.visitor;

public interface IRoom {
    void accept(IRoomVisitor visitor);
}
