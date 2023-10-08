```java
class HW03 extends App {
    static class Player {
        Vector3 color;
        double radius;
        Vector2 position;
    }

    static class Turret {
        Vector3 color;
        double radius;
        Vector2 position;
        int health;
        int framesSinceFired;
    }

    static class Bullet {
        Vector3 color;
        double radius;
        Vector2 position;
        Vector2 velocity;
        boolean alive;
        int age;
        int type;

        static final int TYPE_PLAYER = 0;
        static final int TYPE_TURRET = 1;
    }

    ////////////////////////////////////////////////////////////////////////////

    Player player;

    Turret[] turrets;

    // bullets is a big, fixed-size array of Bullet objects (slots)
    // initially all bullets are "dead," i.e. not updated or drawn
    // think of dead bullets as empty slots in the bullets array
    Bullet[] bullets;

    ////////////////////////////////////////////////////////////////////////////

    void setup() {
        player = new Player();
        player.position = new Vector2(0.0, -40.0);
        player.radius = 4.0;
        player.color = new Vector3(Vector3.cyan);

        turrets = new Turret[2];
        for (int turretIndex = 0; turretIndex < turrets.length; ++turretIndex) {
            turrets[turretIndex] = new Turret();
            Turret turret = turrets[turretIndex];
            turret.radius = 8.0;
            turret.color = new Vector3(Vector3.red);
            turret.health = 3;
        }
        turrets[0].position = new Vector2(-40.0, 0.0);
        turrets[1].position = new Vector2( 40.0, 0.0);

        bullets = new Bullet[256];
        for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
            bullets[bulletIndex] = new Bullet();
        }
    }

    void fireBullet(Vector2 position, Vector2 velocity, double radius, Vector3 color, int type) {
        for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
            Bullet bullet = bullets[bulletIndex];
            if (!bullet.alive) { // write to first empty ("dead") slot in bullets array
                bullet.position = new Vector2(position);
                bullet.velocity = new Vector2(velocity);
                bullets[bulletIndex].radius = radius;
                bullet.color = new Vector3(color);
                bullet.alive = true;
                bullet.age = 0;
                bullet.type = type;

                break;
            }
        }
    }

    boolean circleCircleIntersection(Vector2 centerA, double radiusA, Vector2 centerB, double radiusB) {
        return (Vector2.distanceBetween(centerA, centerB) < (radiusA + radiusB));
    }

    void loop() {
        { // player
            if (keyHeld('W')) { player.position.y += 1.0; }
            if (keyHeld('A')) { player.position.x -= 1.0; }
            if (keyHeld('S')) { player.position.y -= 1.0; }
            if (keyHeld('D')) { player.position.x += 1.0; }
            if (keyPressed('I')) { fireBullet(player.position,    Vector2.up.times(2.0), 3.0, player.color, Bullet.TYPE_PLAYER); }
            if (keyPressed('J')) { fireBullet(player.position,  Vector2.left.times(2.0), 3.0, player.color, Bullet.TYPE_PLAYER); }
            if (keyPressed('K')) { fireBullet(player.position,  Vector2.down.times(2.0), 3.0, player.color, Bullet.TYPE_PLAYER); }
            if (keyPressed('L')) { fireBullet(player.position, Vector2.right.times(2.0), 3.0, player.color, Bullet.TYPE_PLAYER); }
            drawCircle(player.position, player.radius, player.color);
        }

        for (int turretIndex = 0; turretIndex < turrets.length; ++turretIndex) {
            Turret turret = turrets[turretIndex];
            if (turret.health <= 0) { continue; } // skip dead turrets

            // update
            ++turret.framesSinceFired;
            if (turret.framesSinceFired == 32) {
                turret.framesSinceFired = 0;
                fireBullet(turret.position, Vector2.directionVectorFrom(turret.position, player.position), 2.0, turret.color, Bullet.TYPE_TURRET);
            }

            // draw
            drawCircle(turret.position, turret.radius, turret.color);
        }

        // bullets
        for (int bulletIndex = 0; bulletIndex < bullets.length; ++bulletIndex) {
            Bullet bullet = bullets[bulletIndex];
            if (!bullet.alive) { continue; } // skip dead bullets

            // // update
            // kill bullets that are too old (they're probably off-screen)
            if (bullet.age++ > 128) {
                bullet.alive = false;
            }
            // "physics"
            bullet.position = bullet.position.plus(bullet.velocity);
            // collision
            if (bullet.type == Bullet.TYPE_PLAYER) {
                for (int turretIndex = 0; turretIndex < turrets.length; ++turretIndex) {
                    Turret turret = turrets[turretIndex];
                    if (turret.health <= 0) { continue; } // skip dead turrets

                    if (circleCircleIntersection(bullet.position, bullet.radius, turret.position, turret.radius)) {
                        bullet.alive = false;
                        --turret.health;
                    }
                }
            } else if (bullet.type == Bullet.TYPE_TURRET) {
                // the game is more fun if your hit-box (hit-circle?) is smaller than your sprite (drawn circle)
                if (circleCircleIntersection(bullet.position, bullet.radius, player.position, player.radius / 2.0)) {
                    reset(); return; // NOTE: see writeup for explanation of how to call reset()
                }
            }

            // draw
            drawCircle(bullet.position, bullet.radius, bullet.color);
        }
    }

    public static void main(String[] arguments) {
        App app = new HW03();
        app.setWindowBackgroundColor(0.0, 0.0, 0.0);
        app.setWindowSizeInWorldUnits(128.0, 128.0);
        app.setWindowCenterInWorldUnits(0.0, 0.0);
        app.setWindowHeightInPixels(512);
        app.setWindowTopLeftCornerInPixels(64, 64);
        app.run();
    }
}
```