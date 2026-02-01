package behavioural.visitor;

import java.util.ArrayList;
import java.util.List;

public class VisitorClient {
    public static void main(String[] args) {
        List<IRoom> roomList = new ArrayList<>();
        roomList.add(new StandardRoom(101));
        roomList.add(new DeluxeRoom(202, true));
        roomList.add(new SuiteRoom(303, 3));

        IRoomVisitor roomServiceVisitor = new RoomServiceVisitor();
        IRoomVisitor houseKeepingVisitor = new HouseKeepingVisitor();

        for (IRoom room: roomList) {
            room.accept(roomServiceVisitor);
            room.accept(houseKeepingVisitor);
        }

    }
}
