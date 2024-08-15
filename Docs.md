# 🐮 Cow.java
*Cow.java is a simple Java dialect and game library designed to prepare you to program in C*

## 🆎 primitive types
- Use `boolean` for truth values, `double` for real numbers, `int` for (signed) integers, and `char` for characters
    - NOTE: do NOT use `byte`, `short`, `long`, or `float`

## 🖨️ print
- `PRINT(thing);` is like `System.out.println(thing);` but works for arrays

## 📏 math
- `MIN(a, b)`, `MAX(a, b)`, and `ABS(a)` work for `int`'s and `double`'s
    - `ABS(a)` returns $|a|$
- `double SQRT(double a);` returns $\sqrt{a}$
- `int MODULO(int a, int b);` is like `a % b` but works for negative numbers (like Python's `%` 🐍)
- `int ROUND(double a); // TODO`

## 🐄 app
- `void beginFrame();` is used like this to create a game/app with a setup-loop structure

    ```java
    class MyApp extends Cow {
        public static void main(String[] arguments) {
            // setup
            ...
            while (beginFrame()) {
                // loop
                ...
            }
        }   
    }
    ```

## 🎹 keyboard
- `boolean keyPressed(char key);` returns whether `key` was pressed on your keyboard during the previous frame
    - `keyPressed('A')` returns whether the key labeled `A` was just pressed on your keyboard
        - do NOT use `keyPressed('a')` (there is no key labeled `a` on your keyboard)
        - for uppercase and lowercase  use `(keyHeld(SHIFT) && keyPressed('A'))` and `((!keyHeld(SHIFT)) && keyPressed('A'))`
- `boolean keyHeld(char key);` returns whether `key` is currently held on your keyboard
- `boolean keyReleased(char key);`
- `boolean keyToggled(char key);` is useful for creating "toggle switches"
    - `keyToggled('A')` will be `false` if `A` has never been pressed, `true` if it has been pressed once, `false if it has been pressed twice, ...

## 🔑 keys
- `char LEFT_ARROW_KEY`, `RIGHT_ARROW_KEY;`
- `char BACKSPACE`, `DELETE`;
- `char SHIFT, CONTROL, COMMAND, ALT;`
- `char ENTER;`

## 🐭 mouse
- `double xMouse;` is the x-coordinate of the current mouse position
    - $x$ increases as we move from left to right
- `double yMouse;` is the y-coordinate of the current mouse position
    - $y$ increases as we move from bottom to top
- `boolean mousePressed;` is whether your left mouse button was pressed during the previous frame
- `boolean mouseHeld;` is whether your left mouse button is currently held
- `boolean mouseReleased;`

## ✏️  draw
*The style arguments `color` and `thickness` are optional*.

- `void drawLine(double x1, double y1, double x2, double y2, Color color, double thickness);` draws a line connecting $(x_1, y_1)$ and $(x_2, y_2)$
- `void drawCircle(double x, double y, double radius, Color color);` draws a circle with center $(x, y)$ and radius $r$
- `void drawRectangle(double x1, double y1, double x2, double y2, Color color);` draws a rectangle with corners $(x_1, y_1)$ and $(x_2, y_2)$

## 🎨 color
*`class Color;` is Java's color class. We won't worry about it too much.*
- `Color RED, ORANGE, YELLOW, GREEN, BLUE, PURPLE;`
- `Color BLACK, GRAY, WHITE;`
- `Color MAGENTA, CYAN, ORANGE, PINK, BROWN;`

## 🖼️ canvas
- `canvasConfig(double left, double bottom, double right, double top, Color color, int maxDimensionInPixels)`; can be used to set up the canvas coordinate system and size
    - the left-bottom corner of the canvas is $(x_\text{left}, y_\text{bottom})$ in "world units"
    - the right-top corner of the canvas is $(x_\text{right}, y_\text{top})$ in "world units"
    - the canvas is cleared to `color` each `beginFrame()`
    - the longer side of the canvas is `maxDimensionInPixels` pixels long on your screen
    - NOTE: the `color` and `maxDimensionInPixels` arguments are optional
    - NOTE: calling this function at all is optional
        - NOTE: if you're going to call it, put it above `while (beginFrame()) { ... }`

