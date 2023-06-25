```
_________   _...._              .--.   _..._             
\        |.'      '-.           |__| .'     '.           
 \        .'```'.    '.         .--..   .-.   .     .|   
  \      |       \     \   __   |  ||  '   '  |   .' |_  
   |     |        |    |.:--.'. |  ||  |   |  | .'     | 
   |      \      /    ./ |   \ ||  ||  |   |  |'--.  .-' 
   |     |\`'-.-'   .' `" __ | ||  ||  |   |  |   |  |   
   |     | '-....-'`    .'.''| ||__||  |   |  |   |  |   
  .'     '.            / /   | |_   |  |   |  |   |  '.' 
'-----------'          \ \._,\ '/   |  |   |  |   |   /  
                        `--'  `"    '--'   '--'   `'-'   

Use array lists to give Microsoft Paint a run for its money :D
```

# Rubric
* **A** (95)
    * Click and drag to draw a stroke
    * Each stroke is a random color
    * Press `X` to flip the drawing horizontally

[[/images/test.gif]]

* **S** (100) -- Frame by frame animation (flip book)
    * Press `S` to save keyframe
    * Press `P` to playback animation
    * (optional) Implement basic [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning) (_e.g.,_ just one previous frame).

<!-- _Note:_ This sequence of steps is just a rough guide. Don't forget to experiment and to follow your heart. -->

# Guidelines

* Use `drawLine(...)` to draw.
* Use whatever array list implementation you like.
    * ✨ `ToyArrayList<ElementType>`
    * Java's [`ArrayList<ElementType>`](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
        * _Note:_ You will need to `import java.util.ArrayList;`

# Starter Code
```java
// // Implement and test one thing at a time!
// TODO ??? how do they get from here into a place where they can run
// TODO: Build and run this starter code.
// TODO: Experiment with the starter code until you (mostly) understand every single line.
// TODO: Create (and System.out.println(...)) a single stroke.
// TODO: Draw a single stroke.
// TODO: Create and draw multiple strokes.
// TODO: Different colored strokes. 
// TODO: Add ability to flip the drawing.
// TODO: ???

class Paint extends App {
    public static void main(String[] arguments) { new Paint().run(); }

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
        drawLine(new Vector2(0.0, 0.0), mousePosition, new Vector3(1.0, 1.0, 1.0));
    }
}
```

<!-- video; hours spent; expected grade -->