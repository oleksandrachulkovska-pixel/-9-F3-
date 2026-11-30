package hotel;

public class Booking {

    private final Room room;
    private final int nights;

    public Booking(Room room, int nights) {

        if (room == null) {
            throw new IllegalArgumentException(
                    "Номер не може бути порожнім"
            );
        }

        if (nights <= 0) {
            throw new IllegalArgumentException(
                    "Кількість ночей має бути більшою за нуль"
            );
        }

        this.room = room;
        this.nights = nights;
    }

    public double calculateCost() {
        return room.getDailyPrice() * nights;
    }

    public void displayBooking() {

        System.out.println("Інформація про бронювання:");
        room.displayInfo();

        System.out.println("Кількість ночей: " + nights);
        System.out.println("Загальна вартість: "
                + calculateCost() + " грн");

        System.out.println("--------------------------------");
    }
}