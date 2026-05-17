package hotel;

// Inheritance
public class LuxuryRoom extends Room {

    // Constructor
    public LuxuryRoom(int roomNumber) {

        super(roomNumber);

    }

    // Method Overriding
    @Override
    public void showRoom() {

        System.out.println("Luxury Room " + getRoomNumber() + " is Available/Booked status hidden (VIP)");

    }
}
