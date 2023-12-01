[[https://github-production-user-asset-6210df.s3.amazonaws.com/5091875/286083112-db77400f-951f-44e3-a106-69bcf2703b93.png]]

#### The final project is effectively an open-ended Homework.

* You can use [Cow.java](https://github.com/james-bern/CS136/blob/main/Cow.java) (**✨ grab a fresh copy!--it has a bugfix you may need**) or any of the past homework, but you do not have to.
* You must get permission beforehand if you want to use a language other than Java.
* You must get permission beforehand if you want to use any external code other than past homeworks and Cow.java.
* You must get permission beforehand if you want to work with a partner.
    * Note: Your project will have to be twice as good because there are two of you. 🙂👍

#### You may do your final project on whatever you like, provided you can answer the following questions.

1. What is the title of my project?
1. What data structures will I use? Note: Arrays count.
1. What is the game/app that I am proposing? Who or what lives in it? What does it do? How does it *feel*?
1. Will the viewer/player interact with my project? How so?
1. Does Jim think my project is doable? What is my fallback plan if my project ends up being harder/more time-consuming than I expect? What extensions can I do if my project ends up being easier/less time-consuming than I expect?
1. What is the very first thing I will implement? (Drawing "the data" is usually a good first step.)

#### Here is a great example:

1. Woo!-doku
1. 2D array to represent the board.
1. A color sudoku board, that does a happy dance when you solve it.
1. Click to select cells. Type numbers on the keyboard to fill in numbers.
1. Yes! And you can write a sudoku solver or automatic board generation if you have extra time!
1. Store a board I found on the internet as a 2D array (`-1`'s for empty cells) and draw it to the Terminal using `System.out.println`.

### Tutorial Code
```java
class CowTutorial extends App {
    // NxN grid
    // each grid cell is 1 unit long (this part set up in main)
    static int N = 16;

    // helper function for point-in-rectangle
    boolean inBetween(double x, double x_min, double x_max) {
        return (x > x_min) && (x < x_max);
    }

    // "state" for parabolic motion
    Vector2 s; // position
    Vector2 v; // velocity
    Vector2 a; // acceleration
    double h;  // timestep ("delta t")

    void setup() {
        s = new Vector2(0.0, 0.0);
        v = new Vector2(2.0, 4.0);
        a = new Vector2(0.0, -1.0);
        h = 0.1;
    }

    void loop() {
        // highlight mouse's square in grid
        if (true) {
            // highlight square
            int x = (int) mousePosition.x;
            int y = (int) mousePosition.y;
            drawCornerRectangle(new Vector2(x, y), new Vector2(x + 1, y + 1), Vector3.yellow);

            // draw grid
            for (int i = 0; i <= N; ++i) {
                drawLine(new Vector2(0.0, i), new Vector2(N, i), Vector3.black);
                drawLine(new Vector2(i, 0.0), new Vector2(i, N), Vector3.black);
            }
        }

        // is mouse in rectangle?
        if (true) {
            Vector2 lowerLeftCorner = new Vector2(10.0, 40.0);
            Vector2 upperRightCorner = new Vector2(30.0, 70.0);
            drawCornerRectangle(lowerLeftCorner, upperRightCorner, Vector3.blue);

            boolean isMouseInsideOfTheRectangle =
                inBetween(mousePosition.x, lowerLeftCorner.x, upperRightCorner.x)
                && inBetween(mousePosition.y, lowerLeftCorner.y, upperRightCorner.y);

            Vector3 circleColor;
            if (isMouseInsideOfTheRectangle) {
                circleColor = Vector3.red;
            } else {
                circleColor = Vector3.green;
            }

            drawCircle(mousePosition, 0.1, circleColor);
        }

        // parabolic (projectile) motion
        if (true) {
            // explicit euler update
            v = v.plus(a.times(h)); // v += h * a;
            s = s.plus(v.times(h)); // s += h * v;
            drawCircle(s, 0.2, Vector3.red);
        }
    }

    public static void main(String[] arguments) {
        App app = new CowTutorial();

        app.setWindowBackgroundColor(Vector3.white);

        // // the units of your game
        // make world an N x N square
        app.setWindowSizeInWorldUnits(N, N);
        // put world origin in lower left corner of the screen
        app.setWindowCenterInWorldUnits(N / 2, N / 2);

        // // NOT the units of your game
        // how much of your screen the window takes up
        app.setWindowHeightInPixels(1024);
        // where the window spawns on your screen
        app.setWindowTopLeftCornerInPixels(16, 16);

        app.run();
    }
}
```

### "Starter Code" (this is just taken from our [Documentation](https://github.com/james-bern/CS136/wiki/Documentation#-app))
```java
class HW13 extends App {
    Vector2 chaserPosition;
    double time;

    void setup() {
        chaserPosition = new Vector2();
        time = 0.0;
    }

    void loop() {
        if (!keyToggled('P')) { time += 0.0167; }
        if (mouseHeld) {
            chaserPosition = chaserPosition.plus(Vector2.directionVectorFrom(chaserPosition, mousePosition));
        }
        drawLine(chaserPosition, mousePosition, Vector3.white);
        drawCircle(chaserPosition, 2.0, Vector3.rainbowSwirl(time));
        drawCenterRectangle(mousePosition, new Vector2(4.0), Vector3.cyan);
    }

    public static void main(String[] arguments) {
        App app = new HW13();
        app.setWindowBackgroundColor(Vector3.black);

        // The actual coordinate system of your game.
        app.setWindowSizeInWorldUnits(64.0, 64.0); // The width and height of your window.
        app.setWindowCenterInWorldUnits(0.0, 0.0); // The center of your window.

        // NOT the actual coordinate system of your game.
        app.setWindowHeightInPixels(512); // Number of pixels high the window is on your screen.
        app.setWindowTopLeftCornerInPixels(64, 64); // Where the actual window pops up on you screen.

        app.run();
    }
}
```

### Cow.java App reference

[[https://github-production-user-asset-6210df.s3.amazonaws.com/5091875/286314762-916de666-3c1b-48bf-9348-200decbdf3ca.png]]