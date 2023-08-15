![https://store.steampowered.com/app/1426300/The_Binding_of_Isaac_Repentance/](https://cdn.cloudflare.steamstatic.com/steam/apps/1426300/extras/new_70.gif)

# README (Before Lab)

## Vector2
* our first class is CSCI 136 is `Vector2`, which represents a 2D mathematical vector
    * 
    ```java
    class Vector2 {
        double x;
        double y;
    }
    ```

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


# Rubric

# Submission Instructions

# Starter Code