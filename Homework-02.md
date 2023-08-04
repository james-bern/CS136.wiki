# README
## [ElementaryCellularAutomaton](https://mathworld.wolfram.com/ElementaryCellularAutomaton.html)
* Learn about how Wolfram's 1D automata work.
* Try simulating Rule 22 on paper.
## swap pattern
Imagine you want to swap the values of two variables.

This naive solution doesn't work.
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
## current-next pattern
A related situation is when you want to update elements of array _based on other elements of that array._
For example, imagine that I have an 
``` java
{ // BAD WRONG update
}
```
The solution is to use a temporary variable.
```java
int[] current = new int[16];
{ // update
    int[] next = new int[current.length];
    
}
```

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