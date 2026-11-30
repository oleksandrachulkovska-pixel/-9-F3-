package hotel;

public abstract class Room {

    private final String type;
    private final double dailyPrice;
    private final int comfortLevel;

    public Room(String type, double dailyPrice, int comfortLevel) {

        if (dailyPrice <= 0) {
            throw new IllegalArgumentException(
                    "Ціна має бути більшою за нуль"
            );
        }

        if (comfortLevel < 1 || comfortLevel > 5) {
            throw new IllegalArgumentException(
                    "Рівень комфорту має бути від 1 до 5"
            );
        }

        this.type = type;
        this.dailyPrice = dailyPrice;
        this.comfortLevel = comfortLevel;
    }

    public String getType() {
        return type;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public int getComfortLevel() {
        return comfortLevel;
    }

    public void displayInfo() {
        System.out.println("Тип номера: " + type);
        System.out.println("Ціна за добу: " + dailyPrice + " грн");
        System.out.println("Рівень комфорту: " + comfortLevel + "/5");
    }
}