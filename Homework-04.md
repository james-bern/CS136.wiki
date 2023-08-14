![https://andymation.squarespace.com](https://images.squarespace-cdn.com/content/v1/5b1e8e5e12b13fe583922460/1528838824171-OBR13MWKUKJSIPQCV99H/grumpy-anim.gif?format=2500w)

# Rubric
* **To get a B:**
    * Create a drawing app like the MS Paint pencil tool.
        * Click and drag to draw strokes.
        * (optional) Press `X` to flip your drawing horizontally.
        * (optional) Press `Y` to flip your drawing vertically.
    * **Note:** You may use whatever array list implementation you like (*e.g.,* java.util's `ArrayList<ElementType>` or our `ToyArrayList<ElementType>`)

* **To get an A:**
    * Create a frame by frame animation (flip book) app.
        * Press `S` to save a frame of animation.
        * Press `P` to play back the animation.
        * (optional) Implement basic [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning).
        * (optional) Let the user scrub through the frames with the `,` and `.` keys (`,` for previous frame, `.` for next frame). 

* **To get an S:**
    * Implement everything above including the optional parts.
    * Add at least one other feature of your own choosing. 🙂

# Guidelines

* Use `drawLine(...)` to draw.
* Use whatever array list implementation you like.
    * ✨ `ToyArrayList<ElementType>`
    * Java's [`ArrayList<ElementType>`](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
        * _Note:_ You will need to `import java.util.ArrayList;`

# Starter Code
```java
import java.util.*;
class FlipBook extends App {
    void setup() {
        System.out.println("Press Q to quit.");
        System.out.println("Press R to rerun setup().");
    }

    void loop() {
        if (mousePressed) {
            System.out.println("Mouse Pressed");
        }
        if (mouseHeld) {
            System.out.println("Mouse Held");
        }
        drawLine(new Vector2(0.0, 0.0), mousePosition, Vector3.cyan);
    }

    public static void main(String[] arguments) { new FlipBook().run(); }
}
```