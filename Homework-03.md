![https://store.steampowered.com/app/1426300/The_Binding_of_Isaac_Repentance/](https://cdn.cloudflare.steamstatic.com/steam/apps/1426300/extras/new_70.gif)

# README (Before Lab)

## Vector2
* i wrote a class caleed [`Vector2`](https://github.com/james-bern/CS136/wiki/Documentation#-vector2-vector3), which represents a 2D mathematical vector (or point)
   * *e.g.,* in high-school geometry, $(0.0, 0.0)^T$ was the origin of the plane
       * the specific notation is not important; what matters is that there is an $x$-coordinate and a $y$-coordinate that we can store these as doubles!
* here is an excerpt of the class:
    ```java
    class Vector2 {
        // // instance variables
        double x;
        double y;

        // // constructors
        // Option A: default constructor (instance variables cleared to zero automatically)
        Vector2() { }
        // Option B: specify x and y separately
        Vector2(double x, double y) {
            this.x = x;
            this.y = y;
        }
        // Option C: copy x and y from some other Vector2 instance/object
        Vector2(Vector2 other) {
            this.x = other.x;
            this.y = other.x;
        }

        // // instance methods
        Vector2 add(Vector2 other) {
            return new Vector2(this.x + other.x, this.y + other.y);
        }
    }
    ```

### examples

```math
\mathbf{a} = \begin{bmatrix}1.0\\2.0\end{bmatrix}
```

```java
Vector2 a = new Vector2();
a.x = 1.0;
a.y = 2.0;
```

```java
Vector2 a = new Vector2(1.0, 2.0);
```

```math
\displaylines{\mathbf{a} = \begin{bmatrix}1.0\\2.0\end{bmatrix}\\
\mathbf{b} = \begin{bmatrix}3.0\\4.0\end{bmatrix}\\
\mathbf{c} = \mathbf{a} + \mathbf{b}}
```
```java
Vector2 a = new Vector2(1.0, 2.0);
Vector2 b = new Vector2(3.0, 4.0);
Vector2 c = a.plus(b);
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