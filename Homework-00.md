![image](https://github.com/james-bern/CS136/assets/5091875/73f90b26-2990-46b1-a3a5-41c557eb652a)

# Rubric
* **A** (95)
    * Extend the starter code so that it tells the player how many days they have been in the room when they wake up. Each time they go to sleep, this number should increase by one.
    * Extend the starter code to make the game a bit more fun and tell us something unique about you (_e.g._, that you like to cook; that you don't like the number three; or that your favorite color is clear) 🙂👍
    * **Note:** Please write all your code inside of the `main` function.
    * **Hint:** You can use the `Interactions` pane to quickly test things out.
    * **Hint:** We have [Documentation](https://github.com/james-bern/CS136/wiki/Documentation). It's like Geeks for Geeks but with more emojis.
    * **Hint:** The starter code follows a classic setup-loop structure.
        ```java
        public static void main(String[] arguments) {

            // setup
            System.out.println(“This line gets executed only once.”);
        
            while (true) {

                // loop
                System.out.println(“This line gets executed over and over.”);
                
            }

        }
* **S** (100) -- Make something awesome (that is still, somehow, a text-based choice game)! 👽

# Submission Instructions
Submission is by **live demo** (i.e., you do not actually submit code).

Just let us play your game and we will let you know where your code falls on the above rubric.
* You can demo to **Jim** after class or during his help hours.
* ? Lida
* You can demo to a **Grading TA** during their help hours.
* You can demo as many times as you want, until you get the grade that you want.

TODO: ?? SEPARATE DEMO AND HELP HOURS

TODO: MUST HAVE SUBMITTED BEFOREHAND

TODO: (DEMO HOURS IN LAB)

# Starter Code (`HW00.java`)

```java
import java.util.*;

class Main {
    public static void main(String[] arguments) {
        System.out.println("Welcome to CS136!");
        while (true) {
             System.out.println("You awaken in a dark room...");
             System.out.println("- Type 1 and press Enter to go back to sleep.");
             System.out.println("- Type 2 and press Enter to turn on the lights.");
            
            int choice = Helpers.getIntFromUser();
            if (choice == 1) {
                System.out.println("You go to sleep. It is awesome.");
            } else if (choice == 2) {
                System.out.println("Congratulations, you have turned on the lights. :) The game is now over.");
                break;
            }
        }
    }
}

class Helpers {
    // Waits for the user to type an integer and press Enter.
    // Returns the (first) integer the user typed.
    // If the user typed something other than an integer, e.g, false, prints an error and returns Integer.MIN_VALUE.
    static int getIntFromUser() {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        }
        System.out.println("[scannerNextInt] ERROR: user did not type an integer; returning Integer.MIN_VALUE.");
        return Integer.MIN_VALUE; 
    }
}
```