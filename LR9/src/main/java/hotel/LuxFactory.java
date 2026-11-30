package hotel;

public class LuxFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new LuxRoom();
    }
}