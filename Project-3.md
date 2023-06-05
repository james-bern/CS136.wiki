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
```

# Overview

Let's use array lists to give MS Paint a run for its money :D

# Rubric
* **A** (95)
    * Click and drag to draw a stroke
    * Press `X` to flip the drawing horizontally

[[/images/test.gif|ALT TEXT]]

* **S** (100) -- Can do frame by frame animation (flip book) -- press `S` to save keyframe, press `P` to playback animation. I also implemented basic [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning) (just one previous frame) to help me animate.

<!-- _Note:_ This sequence of steps is just a rough guide. Don't forget to experiment and to follow your heart. -->

# Guidelines

* Use `drawLine(...)` to draw.
* Use whatever array list implementation you like.
    * ✨ `ToyArrayList<ElementType>`
    * Java's [`ArrayList<ElementType>`](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
        * _Note:_ You will need to `import java.util.ArrayList;`

# Starter Code
```java
class Paint extends App {
    public static void main(String[] arguments) { new Paint().run(); }

    void setup() {
        System.out.println("Press Q to quit.");
        System.out.println("Press R to rerun setup().");
    }

    void loop() {
        if (mousePressed) { System.out.println("Mouse Pressed"); }
        if (mouseHeld) { System.out.println("Mouse Held"); }
        drawLine(new Vector2(0.0, 0.0), mousePosition, new Vector3(1.0, 1.0, 1.0));
    }
}
```

# [Documentation](https://github.com/james-bern/CS136/wiki/Documentation)

# Optional TODO List
**You can copy this into your file and delete TODO's as you go :)**
```java
// TODO: Build and run the starter code.
//
```

# Hints
* 

# How to Submit
* TODO upload to glow...
    * Record a video of your project using [OBS Studio](#).
        * Here is a [OBS Tutorial](#).
* hours spent;
* expected grade;
