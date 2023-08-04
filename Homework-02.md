[[https://upload.wikimedia.org/wikipedia/commons/e/e6/Conways_game_of_life_breeder_animation.gif]]

# README
## [array Documentation](https://github.com/james-bern/CS136/wiki/Documentation#%F0%9F%85%B0%EF%B8%8F-array)
## swap
Imagine you want to swap the values of two variables.

This naive solution does NOT work.
```java
int a = 0;
int b = 1;
{ // INCORRECT swap BAD VERY BAD
    a = b; // a stores 1
    b = a; // b stores 1
}
```

The solution is to use a temporary variable.
```java
int a = 0;
int b = 1;
{ // swap
    int tmp = a; // tmp stores 0
    a = b; // a stores 1
    b = tmp; // b stores 0
}
```
## work array
A related situation is when you want to update elements of array _based on other elements of that array._

Here is a concrete example (permuting an array according to itself):
* Consider an array called `array` containing the integers $0, 1, 2, ..., (n - 1)$ all scrambled up.
* We want to (simultaneously) replace `array[i]` with `array[array[i]]` for all $i$.
    * _E.g.,_ $(3, 0, 1, 2) \to (2, 3, 0, 1)$, since for the original array
        * the $3^{rd}$ element is $2$
        * the $0^{th}$ element is $3$
        * the $1^{st}$ element is $0$
        * the $2^{nd}$ element is $1$
    * Try working out what happens to $(2, 3, 0, 1)$? Did you get $(0, 1, 2, 3)$?

This naive solution does NOT work.
``` java
int[] array = { 3, 0, 1, 2 };
{ // BAD WRONG update
    for (int i = 0; i < array.length; ++i) {
       array[i] = array[array[i]];
       // i = 0: array stores { 2, 0, 1, 2 }
       // i = 1: array stores { 2, 2, 1, 2 }
       // i = 2: array stores { 2, 2, 2, 2 }
       // i = 3: array stores { 2, 2, 2, 2 }
    }
}
```

Again, the solution is to use a temporary variable (in this case, I'll use a temporary _array_ aka a "work array.")
```java
int[] array = { 3, 0, 1, 2 };
{ // update
    int[] tmp = new int[array.length]; // tmp stores { 0, 0, 0, 0 }

    for (int i = 0; i < array.length; ++i) {
       tmp[i] = array[array[i]];
       // i = 0: tmp stores { 2, 0, 0, 0 }
       // i = 1: tmp stores { 2, 3, 0, 0 }
       // i = 2: tmp stores { 2, 3, 0, 0 }
       // i = 3: tmp stores { 2, 3, 0, 1 }
    }

    for (int i = 0; i < array.length; ++i) {
       array[i] = tmp[i];
    }
    // array stores { 2, 3, 0, 1 }

    // tmp gets garbage collected
}
```
Note that I could make this particular code more efficient by allocating `tmp` outside of the loop.

## [ElementaryCellularAutomaton](https://mathworld.wolfram.com/ElementaryCellularAutomaton.html)
* Learn about how Wolfram's 1D automata work.
* Try simulating Rule 22 on paper.

# Rubric
* **To get an B:**
    * Simulate `Rule 22` as described below.
        * Initialize an automaton as an array of 79`int`'s.
            * The middlemost int should be '1'; all others should be '0'.
            * **Hint:** You can prototype this part in the `Interactions` pane.
        * For 31 generations...
            * Print the automaton using exactly one call to `System.out.println`
                * **Hint:** Print as below, where live cells are marked with an `'X'` and dead cells are marked with a `' '`.
                * **Hint:** You will need to build up a `String`
            * Update the automaton according to Rule 22
    * **Note:** All your code must be in the body of the function `simulate1DAutomaton`.
    * **Hint:** The first 16 generations should look like this.
        ```
                                               X                                       
                                              XXX                                      
                                             X   X                                     
                                            XXX XXX                                    
                                           X       X                                   
                                          XXX     XXX                                  
                                         X   X   X   X                                 
                                        XXX XXX XXX XXX                                
                                       X               X                               
                                      XXX             XXX                              
                                     X   X           X   X                             
                                    XXX XXX         XXX XXX                            
                                   X       X       X       X                           
                                  XXX     XXX     XXX     XXX                          
                                 X   X   X   X   X   X   X   X                         
                                XXX XXX XXX XXX XXX XXX XXX XXX                              
        ```
         
* **To get an A:**
    * Extend your code to simulate whatever `rule` the user inputs.
    * **Hint:** You will need to consider `rule` in binary (last week's homework should give you some ideas.)

* **To get an S:**
    * Implement 2D Conway's Game of Life.
        * **Hint:** This may be a very challenging bonus problem. Here is a little helper function you'll need to get it animating :)
            ```java
            // You must run your program in a regular Terminal for this function to work.
            // Our Documentation describes how to do this. 
            static void sleepThenClearTerminal(int millisecondsToSleep) {
                try {
                    Thread.sleep(millisecondsToSleep);
                    final String os = System.getProperty("os.name");
                    if (os.contains("Windows")) {
                        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                    } else Runtime.getRuntime().exec("clear");
                } catch (Exception exception) {
                }
            }
            ```


# Submission Instructions
* **Upload** your code file to GradeScope by the due date.
* **Live demo** your code to Jim, Lida, or a Grading TA in Lab.
    * 🚨 **You must do this in order to receive points.**
    * **Demo Checklist**
        * Code doesn't print suuuper slow (this happens if they call `System.out.print` a bunch to print a generation instead of building a `String` and calling `System.out.println` once)
        * `array.length  / 2` is used instead of `39` (they shouldn't have more magic numbers than they need)
        * Rule 22 output looks correct
        * Rules 0-4 match https://mathworld.wolfram.com/ElementaryCellularAutomaton.html
        


# Starter Code

```java
class Main {
    static void simulate1DAutomaton(int rule) {
        // TODO
    }

    public static void main(String[] arguments) {
        simulate1DAutomaton(22);
        // simulate1DAutomaton(0);
        // simulate1DAutomaton(1);
        // simulate1DAutomaton(2);
        // simulate1DAutomaton(3);
        // simulate1DAutomaton(4);
        // simulate1DAutomaton(5);
    }
}
```
