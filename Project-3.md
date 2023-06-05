```
                                                                      
  ,---.                                     ,--.   ,--.        ,--.   
 /  O  \ ,--.--.,--.--. ,--,--.,--. ,--.    |  |   `--' ,---.,-'  '-. 
|  .-.  ||  .--'|  .--'' ,-.  | \  '  /     |  |   ,--.(  .-''-.  .-' 
|  | |  ||  |   |  |   \ '-'  |  \   '      |  '--.|  |.-'  `) |  |   
`--' `--'`--'   `--'    `--`--'.-'  /       `-----'`--'`----'  `--'   
                               `---'                                  
```

# Overview

* Before Lab...
    * Read the [Notes](https://github.com/james-bern/CS136/wiki/Notes#notes-3)
    * Do the [Warmup](https://github.com/james-bern/CS136/wiki/Homework-3#warmup)
    * Do the [Tutorial](https://github.com/james-bern/CS136/wiki/Homework-3#tutorial)


* Before the HW is due...
    * Do the [Project](https://github.com/james-bern/CS136/wiki/Homework-3#project)
    * Submit on [???](#)

# Rubric
* **C** (75) - Warmup and Tutorial completed
* **B** (85) - Project - Can draw multiple strokes; each is a different, random color

[[/images/test.gif|ALT TEXT]]

* **A** (95) - Project - ...
    * Can press `X` to mirror drawing in X
* **S** (100) - Project - Frame by frame animation (flip book) -- press `S` to save keyframe, press `P` to playback animation. I also implemented basic [onion skinning](https://en.wikipedia.org/wiki/Onion_skinning) (just one previous frame) to help me animate.


# Submission Instructions
* TODO upload to glow...
    * Record a video of your project using [OBS Studio](#).
        * Here is a [OBS Tutorial](#).
* hours spent;
* expected grade;

<!-- _Note:_ This sequence of steps is just a rough guide. Don't forget to experiment and to follow your heart. -->

# Project

## Guidelines

* You must use `drawLine(...)` to draw.
* You may use whatever array list implementation you want.
    * `ToyArrayList<ElementType>`
        * more fun (we wrote it ourselves!)
    * Java's [`ArrayList<ElementType>`](https://github.com/james-bern/CS136/wiki/Documentation#-arraylist)
        * more features (for-each loop, extra functions)
        * you will need to `import java.util.ArrayList;`
    * ☠️ Pick one and use it for everything; don't mix and match.

## [Documentation](https://github.com/james-bern/CS136/wiki/Documentation)

## Starter Code
* ☠️ Build and run this code and make sure you understand every line before you start!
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


