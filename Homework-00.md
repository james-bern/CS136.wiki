![image](https://github.com/james-bern/CS136/assets/5091875/cc9cd948-3a77-4ab6-ac0c-f1f3a22057df | width=256px)

```java
import java.util.*;

class Main {
    public static void main(String[] arguments) {
        System.out.println("Welcome to CS136!");
        while (true) {
             System.out.println("----------------------------");
             System.out.println("You awaken in a dark room...");

             System.out.println("- Type 1 and press Enter to go back to sleep.");
             System.out.println("- Type 2 and press Enter to turn on the lights.");
            
            int choice = scannerNextInt();
            if (choice == 1) {
                System.out.println("You go to sleep. It is awesome.");
            } else if (choice == 2) {
                System.out.println("Congratulations, you have turned on the lights. :) The game is now over.");
                break;
            }
        }
    }
    
    // Helper Functions
    static int scannerNextInt() { return new Scanner(System.in).nextInt(); }
}
```