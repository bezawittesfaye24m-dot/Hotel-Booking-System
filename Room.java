package hotel;

public abstract class Room {

    protected int roomNumber;
    private boolean booked;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.booked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public void bookRoom() {
        booked = true;
        System.out.println("Room " + roomNumber + " booked successfully");
    }

    // ABSTRACT METHOD
    public abstract void showRoom();
}