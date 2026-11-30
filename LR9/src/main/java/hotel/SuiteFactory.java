package hotel;

public class SuiteFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new SuiteRoom();
    }
}