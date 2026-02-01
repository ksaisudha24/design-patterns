package behavioural.visitor;

public class HouseKeepingVisitor implements IRoomVisitor {
    @Override
    public void visitStandardRoom(StandardRoom standardRoom) {
        System.out.println("Housekeeping Visiting standard room: " + standardRoom.roomNumber);
    }

    @Override
    public void visitDeluxeRoom(DeluxeRoom deluxeRoom) {
        System.out.println("Housekeeping Visiting deluxe room: " + deluxeRoom.roomNumber);
    }

    @Override
    public void visitSuiteRoom(SuiteRoom suiteRoom) {
        System.out.println("Housekeeping Visiting suite room: " + suiteRoom.roomNumber);
    }
}
