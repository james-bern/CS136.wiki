```java
import java.util.*;

class HW04 extends App {

    ArrayList<ArrayList<ArrayList<Vector2>>> animation;
    int currentFrameIndex;
    double timeSinceLastAutomaticFlip;

    void setup() {
        animation = new ArrayList<>();
        animation.add(new ArrayList<>());
        currentFrameIndex = 0;
        timeSinceLastAutomaticFlip = 0.0;
    }

    void loop() {
        boolean requestAutomaticFlip = false;
        if (keyToggled('p')) {
            timeSinceLastAutomaticFlip += 0.0167;
            if (timeSinceLastAutomaticFlip > 1.0 / 16.0) {
                timeSinceLastAutomaticFlip = 0.0;
                requestAutomaticFlip = true;
            }
        } else {
            timeSinceLastAutomaticFlip = 0.0;
        }

        if (keyPressed('.') || requestAutomaticFlip) {
            currentFrameIndex = (currentFrameIndex + 1) % animation.size();
        }

        if (keyPressed(',')) {
            currentFrameIndex = Math.floorMod(currentFrameIndex - 1, animation.size());
        }

        if (keyPressed('s')) {
            animation.add(++currentFrameIndex, new ArrayList<>());
        }

        // convenience variable
        ArrayList<ArrayList<Vector2>> currentFrame = animation.get(currentFrameIndex % animation.size());

        // x and y flip
        for (int strokeIndex = 0; strokeIndex < currentFrame.size(); ++strokeIndex) {
            ArrayList<Vector2> stroke = currentFrame.get(strokeIndex);

            for (int i = 0; i < stroke.size(); ++i) {
                Vector2 position = stroke.get(i);
                if (keyPressed('x')) { stroke.set(i, new Vector2(-position.x,  position.y)); }
                if (keyPressed('y')) { stroke.set(i, new Vector2( position.x, -position.y)); }
            }
        }

        // create new stroke
        if (mousePressed) {
            currentFrame.add(new ArrayList<>());
        }

        // add point to stroke
        if (mouseHeld) {
            ArrayList<Vector2> activeStroke = currentFrame.get(currentFrame.size() - 1);
            activeStroke.add(new Vector2(mousePosition));
        }

        // draw
        for (int strokeIndex = 0; strokeIndex < currentFrame.size(); ++strokeIndex) {
            ArrayList<Vector2> stroke = currentFrame.get(strokeIndex);

            for (int i = 0; i < stroke.size() - 1; ++i) {
                drawLine(stroke.get(i), stroke.get(i + 1), Vector3.blue);
            }
        }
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