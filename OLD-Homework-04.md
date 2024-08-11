![https://andymation.squarespace.com](https://images.squarespace-cdn.com/content/v1/5b1e8e5e12b13fe583922460/1528838824171-OBR13MWKUKJSIPQCV99H/grumpy-anim.gif?format=2500w)

# README (Before Lab)
## Experience some simple animation software
* Make a simple animation in [Brush Ninja](https://brush.ninja)
    * Press `o` to toggle onion skinning
* Watch a video about [DigiCel's FlipBook](https://digicel.net/flipbook/)


## [`App` Documentation](https://github.com/james-bern/CS136/wiki/Documentation#-app)
## [`ArrayList` Documentation](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
* Java's `ArrayList<ElementType>` is *generic*, which means you get to choose what type `ElementType` is.
    * `ArrayList<Vector2> stroke = new ArrayList<>();` is a list of points, which could store a single pencil stroke.
    * `ArrayList<ArrayList<Vector2>> drawing = new ArrayList<>();` is a list of lists of points, which could store an entire drawing ( a list of strokes).
    * `ArrayList<ArrayList<ArrayList<Vector2>>> animation = new ArrayList<>();` is a list of lists of lists of points, which could store an entire animation (a list of drawings).

# Specification
* **To get a C:**
    * ✅ Starting with the Starter Code at the very bottom of this webpage...Create a drawing app where you can't lift your pencil (just one long, continuous stroke, forever and ever).
        * ✨ **AFTER**
            ```java
            import java.util.*;

            class HW04 extends App {
    
                ArrayList<Vector2> stroke;

                void setup() {
                    stroke = new ArrayList<>();
                }

                void loop() {
                    stroke.add(...);
                    for (int i = 0; i < ...; ++i) {
                        drawLine(..., ..., Vector3.blue);
                    }
                }

                public static void main(String[] arguments) {
                    ...
                }

            }
            ```
* **To get a B:**
    * ✅ Create a drawing app similar to the Microsoft Paint pencil tool.
        * ✅ Click and drag to create strokes (line strips).
            * 🚨 The strokes must be stored in an `ArrayList<ArrayList<Vector2>> drawing;`
        * ✨ A very elegant **B**-solution has `drawing` as its only array list instance variable; it should NOT need an instance variable for `stroke`.

* **To get an A:**
    * ✅ Add a couple fun features.
        * ✅ Press `X` to flip your drawing horizontally.
        * ✅ Press `Y` to flip your drawing vertically.
    * ✅ Create a frame by frame animation (flip-book) app.
        * ✅ Press `S` to create a new frame of animation immediately after the current one, and go to it.
            * 🚨 After pressing `S`, the user should see a blank canvas again.
        * ✅ Press `P` to play (and pause, if you press it again) the whole animation.
            * 🚨 Like the animated GIF at the top of this page, your animation should play slowly enough that you can actually see what's going on! (It should NOT all go by in an extremely fast blur.)
                * 🚨 Do NOT solve this by using `Thread.sleep(...);` or similar. We need the app to remain responsive.
        * ✅ When paused, press `.` (period) to go to the next frame and press `,` (comma) to go to the previous frame.
            * ✅ Treat the list as circular. You can use `Math.floorMod(x, y)`, which is like `x % y` but works the way you want for negative numbers (see Documentation).
        * 🚨 **Example**
            * Imagine you’re on Frame 3 of 10.
            * You press S, which inserts a new blank frame (Frame 4 of 11) and takes you to it.
            * You're now on Frame 4.
            * At this point…
                * ...pressing `.` (period) would take you to Frame 5.
                * ...pressing `,` (comma) would take you back to Frame 3.
        * ✨ A very elegant **A**-solution has `animation` as its only array list instance variable; it should NOT need instance variables for `drawing` or `stroke`.

* **To get an S:**
    * ✅ Implement [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning). The user should be able to see the next few frames and the previous few frames. Try to color your onion skinning like [this](https://helpx.adobe.com/content/dam/help/en/animate/using/frame-by-frame-animation/jcr_content/main-pars/image_2032066213/Onion_skin_frames.PNG.img.PNG).
        * ✅ Treat the list as circular. You can use `Math.floorMod(x, y)`, which is like `x % y` but works the way you want for negative numbers (see Documentation)
    * ✅ Add at least one other (significant) feature of your own choosing. 🙂

# Submission Instructions
* **Upload** your code file to GradeScope by the due date.
* **Live demo** your code to Jim or a Grading TA in Lab.
    * 🚨 **You must do this in order to receive points.**
    * **If you are trying for an S, you must demo to Jim.**


# Starter Code
## [Cow.java](https://raw.githubusercontent.com/james-bern/CS136/main/Cow.java)
## HW04.java
```java
// NOTE: Once you understand how this sample code works,
//       you will want to delete/change most of it. :)

import java.util.*;

class HW04 extends App {
    
    ArrayList<Vector2> foo;
    
    void setup() {
        System.out.println("Press Q to quit.");
        System.out.println("Press R to rerun setup().");
        
        foo = new ArrayList<Vector2>();
        foo.add(new Vector2(0.0, 0.0));
        foo.add(new Vector2(0.0, 1.0));
    }
    
    void loop() {
        if (mousePressed) { System.out.println("Mouse pressed."); }
        if (mouseHeld) { System.out.println("Mouse held."); }
        if (mouseReleased) { System.out.println("Mouse released."); }
        if (keyPressed('S')) { System.out.println("Key S pressed."); }
        if (keyToggled('P')) { System.out.println("Key P toggled."); }
        
        drawLine(foo.get(0), foo.get(1), Vector3.black);
        drawLine(foo.get(1), mousePosition, Vector3.black);
    }
    
    public static void main(String[] arguments) {
        App app = new HW04();
        app.setWindowBackgroundColor(1.0, 1.0, 1.0);
        app.setWindowSizeInWorldUnits(8.0, 8.0);
        app.setWindowCenterInWorldUnits(0.0, 0.0);
        app.setWindowHeightInPixels(512);
        app.setWindowTopLeftCornerInPixels(64, 64);
        app.run();
    }

}
```
# Further Reading
* Animator's Survival Kit ([here](http://www.cs.cmu.edu/~15464-s13/handouts/Animators_Survival_Kit_walks.pdf) is a random chapter)