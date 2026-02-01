package behavioural.visitor;

public class RoomServiceVisitor implements IRoomVisitor {
    @Override
    public void visitStandardRoom(StandardRoom standardRoom) {
        System.out.println("Room Service Visiting standard room: " + standardRoom.roomNumber);
    }

    @Override
    public void visitDeluxeRoom(DeluxeRoom deluxeRoom) {
        System.out.println("Room Service Visiting deluxe room: " + deluxeRoom.roomNumber);
    }

    @Override
    public void visitSuiteRoom(SuiteRoom suiteRoom) {
        System.out.println("Room Service Visiting suite room: " + suiteRoom.roomNumber);
    }
}
