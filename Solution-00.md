```java
import java.util.*;

class HW00 {
    public static void main(String[] arguments) {
        int numberOfDaysInRoom = 0;
        System.out.println("Welcome to CS136!");
        while (true) {
            System.out.println("You awaken in a dark room...");
            System.out.println("- Type 1 and press Enter to go back to sleep.");
            System.out.println("- Type 2 and press Enter to turn on the lights.");
            System.out.println("You have been in the room for " + numberOfDaysInRoom++ + " days."):
            
            int choice = getIntFromUser();
            if (choice == 1) {
                System.out.println("You go to sleep. It is awesome.");
            } else if (choice == 2) {
                System.out.println("Congratulations, you have turned on the lights. :) The game is now over.");
                break;
            }
        }
    }

    // Returns the (first) integer the user typed.
    // Keeps waiting until the user types an int.
    static int getIntFromUser() {
        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextInt()) { scanner.nextLine(); }
        return scanner.nextInt();
    }
}
```