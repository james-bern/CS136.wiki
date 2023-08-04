# README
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
## scratch buffer
A related situation is when you want to update elements of array _based on other elements of that array._

Here is a concrete example (permuting an array according to itself):
* Consider an array called `array` containing the integers $0, 1, 2, ..., (n - 1)$ all scrambled up.
* Replace `array[i]` with `array[array[i]]` for all $i$.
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

Again, the solution is to use a temporary variable (in this case, I'll use an entire temporary array we could call a "scratch buffer".)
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
    // tmp is garbage collected
}
```

## [ElementaryCellularAutomaton](https://mathworld.wolfram.com/ElementaryCellularAutomaton.html)
* Learn about how Wolfram's 1D automata work.
* Try simulating Rule 22 on paper.

# Rubric
* **To get an B:**
    * Initialize an automaton as an array of 79`int`'s.
        * The middlemost int should be '1'; all others should be '0'.
            * **Hint:** `array[array.length / 2]`
    * For 31 generations...
        * Print the automaton using exactly one call to `System.out.println`
            * **Hint:** You will need to build up a `String`
        * Update the automaton according to Rule 22
        * **Example Output**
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
    * Initialize an aut
    * Implement all functions.
    * **Hint:** There are example programs in the `Examples` class!

* **To get an S:**
    * Implement 2D Conway's Game of Life.
        * **Hint:** You will almost certainly need to run in a regular Terminal, not DrJava.
        * **Hint:** You will need some way of clearing the terminal, which will depend on your operating system.

# Submission Instructions
* **Run `Helpers.grade()`** (you can do this whenever you want, as many times as you want), copy the comment it generates, and paste the comment at the top of your code file.
    * 🚨 **You must do this in order to receive points.**
    * You aren't allowed to modify `Helpers.grade()` of the comment that it generates, but you can (and should!) write your own tests directly in `Main.main`.
* **Upload** your code file to GradeScope by the due date.

# Hints
This is just the order in which I implemented things; feel free to follow your heart.

However, if you have literally no idea where to start, read on 🙂
## Implement Rule 22
### Initializing your auatomaton
It 
### Overall idea




# Starter Code

_If you hover your mouse over the code box below, a little button will appear in the upper-right corner that you can click to copy the code. Wow!_