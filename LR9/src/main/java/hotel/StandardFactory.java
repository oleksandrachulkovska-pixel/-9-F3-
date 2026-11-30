package hotel;

public class StandardFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new StandardRoom();
    }
}