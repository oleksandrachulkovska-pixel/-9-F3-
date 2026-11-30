package hotel;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       СИСТЕМА УПРАВЛІННЯ ГОТЕЛЕМ");
        System.out.println("================================");

        // Створення фабрики стандартних номерів
        RoomFactory standardFactory = new StandardFactory();

        // Створення стандартного номера
        Room standardRoom = standardFactory.createRoom();

        // Бронювання стандартного номера на 2 ночі
        Booking standardBooking = new Booking(standardRoom, 2);

        System.out.println("\n1. БРОНЮВАННЯ СТАНДАРТНОГО НОМЕРА");
        standardBooking.displayBooking();


        // Створення фабрики номерів люкс
        RoomFactory luxFactory = new LuxFactory();

        // Створення номера люкс
        Room luxRoom = luxFactory.createRoom();

        // Бронювання номера люкс на 2 ночі
        Booking luxBooking = new Booking(luxRoom, 2);

        System.out.println("\n2. БРОНЮВАННЯ НОМЕРА ЛЮКС");
        luxBooking.displayBooking();


        // Створення фабрики нового типу номера
        RoomFactory suiteFactory = new SuiteFactory();

        // Створення номера Suite
        Room suiteRoom = suiteFactory.createRoom();

        // Бронювання Suite на 3 ночі
        Booking suiteBooking = new Booking(suiteRoom, 3);

        System.out.println("\n3. БРОНЮВАННЯ НОМЕРА SUITE");
        suiteBooking.displayBooking();


        System.out.println("\n================================");
        System.out.println("       РОБОТУ ПРОГРАМИ ЗАВЕРШЕНО");
        System.out.println("================================");
    }
}