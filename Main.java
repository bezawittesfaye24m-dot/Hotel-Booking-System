package hotel;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array + Polymorphism
        Room[] rooms = new Room[3];

        // Constructor
        rooms[0] = new LuxuryRoom(1);
        rooms[1] = new LuxuryRoom(2);

        // Inheritance + Polymorphism
        rooms[2] = new LuxuryRoom(3);

        System.out.println("=== Hotel System ===");
        System.out.println("1. Show Rooms");
        System.out.println("2. Book Room");

        System.out.print("Choose: ");

        // Exception Handling
        try {

            int choice = input.nextInt();

            if (choice == 1) {

                for (Room r : rooms) {

                    r.showRoom();

                }
            }

            if (choice == 2) {

                System.out.print("Enter room number: ");

                int num = input.nextInt();

                rooms[num - 1].bookRoom();

            }

        }

        // Catch error
        catch (Exception e) {

            System.out.println("Invalid Input");

        }

        input.close();
    }
}
