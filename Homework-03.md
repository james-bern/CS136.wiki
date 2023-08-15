![https://store.steampowered.com/app/1426300/The_Binding_of_Isaac_Repentance/](https://cdn.cloudflare.steamstatic.com/steam/apps/1426300/extras/new_70.gif)

# README (Before Lab)

## Vector2
* our first class is CSCI 136 is `Vector2`

## Java Memory Model
* the difference between primitives and non-primitives (objects) is very, very, very important
    * luckily, it's also simple!
* **primitive types** include `bool` `int`, `double`, and `char`
    * `int a;` is "an int"
        ```java
        int a = 1; // a = 1;        a is an int
        int b = a; // a = 1, b = 1; a and b are DIFFERENT ints
                   //               (which happen to have the same value)
        ++a;       // a = 2, b = 1;
        ```     
        <kbd><img width="512" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/84540f2c-ba1f-4771-bff1-e8641c7e667b"></kbd>

* in Java, everything else (*i.e.,* instances/objects of classes) are **non-primitive types**
    * you create a new instance/object of a class using the **`new`** keyword, which returns a **reference** to that instance/object
    * `Vector2 a;` is "a reference to an instance/objects of the Vector2 class"
        ```java
        Vector2 a = new Vector2(0.0, 0.0); // a -> (0.0, 0.0)
        Vector2 b = a;                     // a, b -> (0.0, 0.0);
                                           // a and b are references to the SAME instance of the Vector2 class
                                           // there is only 1 instance because we only called new once!
        a.x = 1.0;                         // a, b -> (1.0, 0.0)
        ```
    * in diagrams, we often draw references as arrows  
        <kbd><img width="512" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/fa49a65a-5685-4f2d-ad6a-abb1bfc05787"></kbd>






## Functions
### What is a function?
* A function is a chunk of code you can "call" from somewhere else.
    * When you call the function, you can supply "arguments" to customize its behavior.
    * Here is the anatomy of a function.
        ```
        RETURN_TYPE functionName(ARG0_TYPE argumentZero, ARG1_TYPE argumentOne ... ) {
            // function body
        }
        ```
    * `void` is a special return type that means a function doesn't return anything
        * `void`-returning functions do NOT need to have any `return` statements (though they may)

### When should you write a function?
* When you have written at least two pieces of code that do basically the same thing, you may choose to "pull them out into a function."
    * Sometimes this is a good idea. Sometimes it is not.
## Classes / Structs
### What is a class?
* A class is a collection of data that if useful to "pass around together."
    * This data takes the form of **member variables** (variables that are "members" of that class) _aka_ fields
    * In languages like Java, a class can have **member functions** (functions that are "members" of that class) _aka_ methods
    * Here is the anatomy of a class.
        ```
        class ClassName {
            
        }
        ```
### When should you write a class?
* When you have some data that is getting annoying to pass around together, you may choose to "pull it out into a class."

## `static`
* A `static` member variable or member function, can be used WITHOUT an instance of a class.

# Rubric

# Submission Instructions

# Starter Code