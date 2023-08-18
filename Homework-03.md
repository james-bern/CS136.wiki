![https://static.wikia.nocookie.net/bindingofisaacre_gamepedia/images/c/c5/NightLightGif.gif/revision/latest?cb=20151026180138](https://static.wikia.nocookie.net/bindingofisaacre_gamepedia/images/c/c5/NightLightGif.gif/revision/latest?cb=20151026180138)

# README (Before Lab)

## Vector2
* i wrote a class caleed [`Vector2`](https://github.com/james-bern/CS136/wiki/Documentation#-vector2-vector3), which represents a 2D mathematical vector (or point)
   * *e.g.,* in high-school geometry, $(0.0, 0.0)^T$ was the origin of the plane, and $(1.0, 0.0)^T$ was the $x$-axis
* here is a simplified version of the class:
```java
class Vector2 {
    // // INSTANCE VARIABLES
    double x;
    double y;

    // // toString() is a special Java method that is called automatically by System.out.print*
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // // CONSTRUCTORS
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

    // // INSTANCE METHODS (called on an instance of the Vector2 class)
    // this + other
    Vector2 add(Vector2 other) {
        return new Vector2(this.x + other.x, this.y + other.y);
    }
    // this - other
    Vector2 minus(Vector2 other) {
        return new Vector2(this.x - other.x, this.y - other.y);
    }

    // // STATIC METHODS (NOT called on an instance of the Vector2 class)
    // distance between points a and b
    static Vector2 distanceBetween(Vector2 a, Vector2 b) {
        Vector2 v = b.minus(a);
        return Math.sqrt(v.x * v.x + v.y * v.y);
    }
}
```

### examples

```math
\mathbf{a} = \begin{bmatrix}1.0\\2.0\end{bmatrix}
```

```java
Vector2 a = new Vector2(1.0, 2.0);
```

```java
// This is the same thing but with more typing.
Vector2 a = new Vector2();
a.x = 1.0;
a.y = 2.0;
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
```java
// This is the same thing but with more typing.
Vector2 a = new Vector2();
a.x = 1.0;
a.y = 2.0;
Vector2 b = new Vector2();
b.x = 3.0;
b.y = 4.0;
Vector2 c = new Vector2();
c.x = a.x + b.x;
c.y = a.y + b.y;
```
```math
\displaylines{\mathbf{a} = \begin{bmatrix}1.0\\2.0\end{bmatrix}\\
\mathbf{b} = \begin{bmatrix}3.0\\4.0\end{bmatrix}\\
d\text{ is the distance between point }\mathbf{a}\text{ to point }\mathbf{b}}
```
```java
Vector2 a = new Vector2(1.0, 2.0);
Vector2 b = new Vector2(3.0, 4.0);
double c = Vector2.distanceBetween(a, b);
```

## Java Memory Model
### primtives
* **primitive types** include `bool` `int`, `double`, and `char`
    * `int a;` is "an int"
#### example
```java
int a = 1; // a = 1;        a is an int
int b = a; // a = 1, b = 1; a and b are DIFFERENT ints
           //               (which happen to have the same value)
++a;       // a = 2, b = 1;
```     
<kbd><img width="512" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/84540f2c-ba1f-4771-bff1-e8641c7e667b"></kbd>
### non-primtives (instances/objects of classess)
* in Java, everything else (*i.e.,* instances/objects of classes) are **non-primitive types**
    * you create a new instance/object of a class using the **`new`** keyword, which returns a **reference** to that instance/object
    * `Vector2 a;` is "a reference to an instance of the Vector2 class"
    * in diagrams, we often draw references as arrows
#### example
```java
Vector2 a = new Vector2(0.0, 0.0); // a -> (0.0, 0.0)
Vector2 b = a;                     // a, b -> (0.0, 0.0);
                                   // a and b are references to the SAME instance of the Vector2 class
                                   // there is only 1 instance because we only called new once!
a.x = 1.0;                         // a, b -> (1.0, 0.0)
```
<kbd><img width="512" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/fa49a65a-5685-4f2d-ad6a-abb1bfc05787"></kbd>

## Circle-Circle Intersection
* Consider two circles A and B.
    * Circle A has center position $\mathbf{p}_A$ and radius $r_A$.
    * Circle B has center position $\mathbf{p}_B$ and radius $r_B$.
    * The two circles intersect if the distance between $\mathbf{p}_A$ and $\mathbf{p}_B$ is less than $r_A + r_B.$

## Skim the [Documentation](https://github.com/james-bern/CS136/wiki/Documentation#-vector2-vector3) for `Vector2`, `Vector3`, and `App`

# Rubric
* **To get an A:**
    * Turn the starter code into a twin-stick shooter.
        * Make the game have two turrets instead of one. They should both fire at the player.
        * Hold `I`, `J`, `K`, or `L` to make the player fire bullets up, left, down, or right once every 8 frames. These "player bullets" should be the same color as the player.
        * If the player gets hit by a turret bullet, the game should reset.
            * Just call `reset();` 🙂👍 
        * If the turret gets hit by a player bullet, that bullet should disappear.
            * You can just set `bullet.alive = false;` 🙂👍       
        * (optional) Turrets have health and die after getting hit a few times.

* **To get an S:**
    * Implement everything above including the optional parts.
    * Make the game good. 🙂
        * Some ideas...
            * When turret gets hit it should flash a different colors.
            * More weapons.
            * Particle effects.
            * Make the turret chase you around.
            * More enemies.
            * ???

# Submission Instructions
* **Upload** your code file to GradeScope by the due date.
* **Live demo** your code to Jim, Lida, or a Grading TA in Lab.
    * 🚨 **You must do this in order to receive points.**
    * **If you are trying for an S, you must demo to Jim.**
    * **Demo Checklist**
        * The player should be able to shoot.
        * The code should have a `Player` instance variable something like `int framesSinceFired;` that they update appropriately to make the player fire once every 8 frames.
        * The code should avoid repetition by creating functions and using arrays and for-loops.
            * The turrets should be stored using something like `Turret[] turrets;`.
                * The turret array should be initialized in `setup` using something like `turrets = new Turret[2];`
                * The turret array should be iterated over in `loop` using something like this:
                    ```java
                    for (int turretIndex = 0; turretIndex < turrets.length; ++turretIndex) {
                        Turret turret = turrets[turretIndex];
                        ...
                    }
                    ```
                    * If the student is already familiar with for-each loops, they are welcome to use something like this instead:
                        ```java
                        for (Turret turret : turrets) {
                            ...
                        }
            * Both the turrets and the player should fire bullets using a function something like `void fireBullet(...) { ... }`, which will need to take the bullet's type (`Bullet.TYPE_PLAYER` or `BULLET.TYPE_TURRET`) as one of its arguments.
            * The circle-circle intersection math should be in exactly one place in the code.
                * Perhaps inside a function like `boolean circleCircleIntersection(...) { ...}`; perhaps not.


# Starter Code
1. Create a folder called `HW03`
1. Download `Cow.java` into that folder
1. Create a new file in that folder called `HW03.java` and copy and paste the starter code inside
1. Open both `Cow.java` and `HW03.java` in DrJava
1. Click on `HW03.java`
1. `Compile` and `Run`
## [Cow.java](https://raw.githubusercontent.com/james-bern/CS136/main/Cow.java)
## HW03.java
```java
class TurretGame extends App {
    
    static class Player {
        Vector2 position;
        double radius;
        Vector3 color;
    }
    
    static class Turret {
        Vector2 position;
        double radius;
        Vector3 color;
        int framesSinceFired;
    }
    
    static class Bullet {
        Vector2 position;
        Vector2 velocity;
        double radius;
        Vector3 color;
        boolean alive;
        int age;
        int type;
        
        static final int TYPE_PLAYER = 0;
        static final int TYPE_TURRET = 1;
    }
    
    ////////////////////////////////////////////////////////////////////////////
    
    Player player;
    
    Turret turret;
    
    // bullets is a big, fixed-size array of Bullet objects (slots)
    // initially all bullets are "dead," i.e. not updated or drawn
    // think of dead bullets as empty slots in the bullets array
    Bullet[] bullets;
    
    ////////////////////////////////////////////////////////////////////////////
    
    void setup() {
        player = new Player();
        player.position = new Vector2(0.0, -40.0);
        player.radius = 4.0;
        player.color = Vector3.cyan;
        
        turret = new Turret();
        turret.position = new Vector2(0.0, 0.0);
        turret.radius = 8.0;
        turret.color = Vector3.red;
        
        bullets = new Bullet[256];
        for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
            bullets[bulletIndex] = new Bullet();
        }
    }
    
    void loop() {
        // player
        if (keyHeld('W')) { player.position.y += 1.0; }
        if (keyHeld('A')) { player.position.x -= 1.0; }
        if (keyHeld('S')) { player.position.y -= 1.0; }
        if (keyHeld('D')) { player.position.x += 1.0; }
        drawCircle(player.position, player.radius, Vector3.cyan);
        
        // turret
        if (turret.framesSinceFired++ == 16) {
            turret.framesSinceFired = 0;
            
            // fire bullet
            for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
                Bullet bullet = bullets[bulletIndex];
                if (!bullet.alive) { // write to first empty ("dead") slot in bullets array
                    bullet.position = turret.position;
                    bullet.velocity = Vector2.directionVectorFrom(turret.position, player.position);
                    bullets[bulletIndex].radius = 2.0;
                    bullet.color = turret.color;
                    bullet.alive = true;
                    bullet.age = 0;
                    bullet.type = Bullet.TYPE_TURRET;
                    
                    break;
                }
            }
        }
        drawCircle(turret.position, turret.radius, Vector3.red);
        
        // bullets
        for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
            Bullet bullet = bullets[bulletIndex];
            
            if (!bullet.alive) { continue; } // skip dead bullets
            
            // kill bullets that are too old (they're probably off-screen)
            if (bullet.age++ > 128) {
                bullet.alive = false;
            }
            
            // "physics"
            bullet.position = bullet.position.plus(bullet.velocity);
            
            // draw
            drawCircle(bullet.position, bullet.radius, bullet.color);
        }
    }
    
    public static void main(String[] arguments) {
        App app = new TurretGame();
        app.setWindowBackgroundColor(0.0, 0.0, 0.0);
        app.setWindowSizeInWorldUnits(128.0, 128.0);
        app.setWindowCenterInWorldUnits(0.0, 0.0);
        app.setWindowHeightInPixels(512);
        app.setWindowTopLeftCornerInPixels(64, 64);
        app.run();
    }
}
```