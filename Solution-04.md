```java
import java.util.*;

class HW04 extends App {

    ArrayList<ArrayList<ArrayList<Vector2>>> animation;
    int currentFrameIndex;
    double timeSinceKeyTogglePRequestedNextFrame;

    void setup() {
        animation = new ArrayList<>();
        animation.add(new ArrayList<>());
        currentFrameIndex = 0;
        timeSinceKeyTogglePRequestedNextFrame = 0.0;
    }

    void loop() {
        boolean keyToggledPRequestingNextFrame = false;
        if (keyToggled('p')) {
            timeSinceKeyTogglePRequestedNextFrame += 0.0167;
            if (timeSinceKeyTogglePRequestedNextFrame > 1.0 / 16.0) {
                timeSinceKeyTogglePRequestedNextFrame = 0.0;
                keyToggledPRequestingNextFrame = true;
            }
        } else {
            timeSinceKeyTogglePRequestedNextFrame = 0.0;
        }

        if (keyPressed('.') || keyToggledPRequestingNextFrame) {
            currentFrameIndex = (currentFrameIndex + 1) % animation.size();
        }

        if (keyPressed(',')) {
            currentFrameIndex = Math.floorMod(currentFrameIndex - 1, animation.size());
        }

        if (keyPressed('s')) {
            animation.add(currentFrameIndex++ + 1, new ArrayList<>());
        }

        ArrayList<ArrayList<Vector2>> curentFrame = animation.get(currentFrameIndex % animation.size());

        for (ArrayList<Vector2> stroke : curentFrame) {
            for (int i = 0; i < stroke.size(); ++i) {
                Vector2 position = stroke.get(i);
                if (keyPressed('x')) { stroke.set(i, new Vector2(-position.x,  position.y)); }
                if (keyPressed('y')) { stroke.set(i, new Vector2( position.x, -position.y)); }
            }
        }

        if (mousePressed) { curentFrame.add(new ArrayList<>()); }
        if (curentFrame.size() > 0) {
            ArrayList<Vector2> activeStroke = curentFrame.get(curentFrame.size() - 1);
            if (mouseHeld) { activeStroke.add(new Vector2(mousePosition)); }

            for (ArrayList<Vector2> stroke : curentFrame) {
                for (int i = 0; i < stroke.size() - 1; ++i) {
                    drawLine(stroke.get(i), stroke.get(i + 1), Vector3.blue);
                }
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