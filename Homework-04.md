![https://andymation.squarespace.com](https://images.squarespace-cdn.com/content/v1/5b1e8e5e12b13fe583922460/1528838824171-OBR13MWKUKJSIPQCV99H/grumpy-anim.gif?format=2500w)

# README (Before Lab)
## Experience some simple animation software
* Make a simple animation in [Brush Ninja](https://brush.ninja)
    * Press `o` to toggle onion skinning
* Watch a video about [DigiCel's FlipBook](https://digicel.net/flipbook/)
## [`ArrayList` Documentation](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
## generics of generics of ...
* Java's `ArrayList<ElementType>` is *generic*, which means you get to say what type `ElementType` is.
    * For example...
        * `ArrayList<Vector2> stroke = new ArrayList<>();` is a list of points, which could store a single stroke of a drawing.
        * `ArrayList<ArrayList<Vector2>> drawing = new ArrayList<>();` is a list of lists of points, which could store an entire drawing ( a list of strokes).
        * `ArrayList<ArrayList<ArrayList<Vector2>>> flipbook = new ArrayList<>();` is a list of lists of lists of points, which could store an entire animation (a list of drawings).
        * `ArrayList<ArrayList<ArrayList<ArrayList<Vector2>>>> portfolio = new ArrayList<>();` is a list of lists of lists of lists of points, which could store a whole animation portfolio (a list of animations)

# Rubric
* **To get a B:**
    * Create a drawing app similar to Microsoft Paint (just the pencil tool).
        * Click and drag to draw strokes (line strips).
        * (optional) Press `X` to flip your drawing horizontally.
        * (optional) Press `Y` to flip your drawing vertically.
    * **Note:** You may use whatever array list implementation you like (*e.g.,* java.util's `ArrayList<ElementType>` or our `ToyArrayList<ElementType>`)
    * **Hint:** You may find it useful to understand this snippet.
        ```java
        for (int i = 0; i < array.length - 1; ++i) {
            int j = i + 1;
            ...
        }
        ```


* **To get an A:**
    * Create a frame by frame animation (flip-book) app.
        * Press `S` to save a frame of animation (a single drawing).
        * Press `P` to play back the whole animation (the flip-book).
        * (optional) Implement basic [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning).
        * (optional) Let the user scrub through the frames with the `,` and `.` keys (`,` for previous frame, `.` for next frame). 

* **To get an S:**
    * Implement everything above including the optional parts.
    * Add at least one other (significant) feature of your own choosing. Recommendation: The ability to make multiple different animations (you're gonna need another list) 🙂

# Submission Instructions
* **Upload** your code file to GradeScope by the due date.
* **Live demo** your code to Jim or a Grading TA in Lab.
    * 🚨 **You must do this in order to receive points.**
    * **If you are trying for an S, you must demo to Jim.**
    * **Demo Checklist**
        * There is exactly one array list stored on the class. Depending on how far the student got, it might be an `ArrayList<Vector2> stroke;`, an `ArrayList<ArrayList<Vector2>> frame;` or an `ArrayList<ArrayList<ArrayList<Vector2>>> flipbook;`.
            * It's possible they store all three, though this is (in my opinion) not the most elegant solution. It's k though.
        * All other code should be in main (there is really no need to write helper functions on this homework.)

# Starter Code
## [Cow.java](https://raw.githubusercontent.com/james-bern/CS136/main/Cow.java)
## HW04.java
```java
// NOTE: Once you understand how this starter code works,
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