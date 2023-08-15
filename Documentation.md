# 🩺 DrJava

**DrJava is the best IDE ever.**

## Open...
1. `File` -> `Open...`
1. Select files
    * You can multi-select a range of files by clicking on the first file in the range and then clicking on the last file in the range while holding `Shift`
    * You can multi-select individual files by clicking on each file while holding `Control`
1. press `Open`

## Compile and Run
1. press `Compile`
1. press `Run`
    * To run with command line arguments in the `Interactions` Pane, use `run ClassName arg0 arg1 ...`, _e.g._, `run Main 42`
1. if you get caught in an infinite loop, press `Reset`
 
## Find / Replace
1. `Edit` -> `Find / Replace` (`Control + F` on Windows, `⌘ + F` on Mac)
1. Fill in `Find Next` and `Replace Next`
1. `Replace` one at a time to be careful; `Replace All` to yolo it.

## Debug
1. press `Compile`
1. `Debugger` -> `Debug Mode`
1. Click and drag the vertical separator to the right so you can see your `Watches`
1. Right-click on a line (Control-click on Mac) -> `Toggle Breakpoint`
1. press `Run`
1. Debug
    * `Resume`, `Step Into`, `Step Over`, `Step Out`
    * In `Watches`, double-click white box under `Name`, type variable name, press `Enter`

# © javac, java
**TODO: This is how to compile and run Java programs without DrJava 😔 Sometimes very helpful and necessary!**

## javac

## java

# ☕️ Java basics

## 🅰️ array
**TODO: A sequence of contiguous elements. For primitive types, they** 
```c
class Element[] {
    final int length;
}
```

* ```int[] array = new int[16];``` creates a new array (in this case, of 16 ints)
* ```double[] array = { 42.0, 0.0, -1.0 };``` creates and initializes an array (in this case, of 3 doubles 42.0, 0.0, and -1.0)
* ```array[i] = foo;``` sets the i-th element of an array (in this case, to foo)
* ```foo = array[i];``` gets the i-th element of an array (and, in this case, assigns it to foo)

```c
int[] array = { 3, 9, 81 };
```

```c
int[] array = new int[8];
for (int i = 0; i < array.length; ++i) {
    array[i] = i;
}
```

```c
int[] array = { 1, 2, 3, 4, 5 };

// reverse array
for (int i = 0; i < array.length / 2; ++i) {
    int j = (array.length - 1) - i;
    int tmp = array[i];
    array[i] = array[j];
    array[j] = tmp;
}
```

## 🧵 String
**Internally, this is an array of characters.**
```c
class String {
    int length();
    char charAt(int index);
    String substring(int beginIndexInclusive, int endIndexExclusive);
}
```

```c
String string = "lorem ipsum dolor";
```

```c
System.out.println("Hello World!");
```

```c
double x = 1.0;
double y = 2.0;
System.out.println("(" + x + ", " + y + ")");
```

# 🔨 java.util.*

## 💪 ArrayList
**An automatically-expanding array, aka a stretchy buffer, dynamic array, vector, ... Internally, this is an array.**
```c
class ArrayList<Element> {
    int size();
    void add(Element element);
    Element get(int index);
    boolean removeElement(Element element);
    void removeElementAt(int index);
}
```

```c
ArrayList<Integer> arrayList = new ArrayList<Integer>();
arrayList.add(3);
arrayList.add(9);
arrayList.add(81);

System.out.println(arrayList); // [3, 9, 81]

arrayList.removeElement(3);

System.out.println(arrayList); // [9, 81]

arrayList.removeElementAt(0);

System.out.println(arrayList); // [81]
```

## 🗺️ Hashtable
**A map/dictionary (similar to Python or Lua's dictionary). Internally, this is an array.**
```c
class Hashtable<Key, Value> {
    void put(Key key, Value value);
    Value get(Key key);
    int size();

    Set<Key> keySet(); // for (Key key : hashMap.keySet()) { ... }
}
```

```c
Hashtable<String, Integer> table = new Hashtable<String, Integer>();
table.put("Ekans", 23);
table.put("Arbok", 24);
table.put("Jigglypuff", -1);
table.put("Jigglypuff", 39);

System.out.println(table.get("Jigglypuff")); // 39

System.out.println(table.get("Ash Ketchum")); // null

System.out.print("{ ");
for (String key : table.keySet()) {
    System.out.print("(" + key + ", " + map.get(key) + "), ");
}
System.out.println("}");
```

# 👩‍🍳 Cookbook
**Some useful ingredients for your code.**
```java
// The names of the first 151 Pokemon in order.
final static String[] pokemon = { "Bulbasaur", "Ivysaur", "Venusaur", "Charmander", "Charmeleon", "Charizard", "Squirtle", "Wartortle", "Blastoise", "Caterpie", "Metapod", "Butterfree", "Weedle", "Kakuna", "Beedrill", "Pidgey", "Pidgeotto", "Pidgeot", "Rattata", "Raticate", "Spearow", "Fearow", "Ekans", "Arbok", "Pikachu", "Raichu", "Sandshrew", "Sandslash", "Nidoran♀", "Nidorina", "Nidoqueen", "Nidoran♂", "Nidorino", "Nidoking", "Clefairy", "Clefable", "Vulpix", "Ninetales", "Jigglypuff", "Wigglytuff", "Zubat", "Golbat", "Oddish", "Gloom", "Vileplume", "Paras", "Parasect", "Venonat", "Venomoth", "Diglett", "Dugtrio", "Meowth", "Persian", "Psyduck", "Golduck", "Mankey", "Primeape", "Growlithe", "Arcanine", "Poliwag", "Poliwhirl", "Poliwrath", "Abra", "Kadabra", "Alakazam", "Machop", "Machoke", "Machamp", "Bellsprout", "Weepinbell", "Victreebel", "Tentacool", "Tentacruel", "Geodude", "Graveler", "Golem", "Ponyta", "Rapidash", "Slowpoke", "Slowbro", "Magnemite", "Magneton", "Farfetch'd", "Doduo", "Dodrio", "Seel", "Dewgong", "Grimer", "Muk", "Shellder", "Cloyster", "Gastly", "Haunter", "Gengar", "Onix", "Drowzee", "Hypno", "Krabby", "Kingler", "Voltorb", "Electrode", "Exeggcute", "Exeggutor", "Cubone", "Marowak", "Hitmonlee", "Hitmonchan", "Lickitung", "Koffing", "Weezing", "Rhyhorn", "Rhydon", "Chansey", "Tangela", "Kangaskhan", "Horsea", "Seadra", "Goldeen", "Seaking", "Staryu", "Starmie", "Mr. Mime", "Scyther", "Jynx", "Electabuzz", "Magmar", "Pinsir", "Tauros", "Magikarp", "Gyarados", "Lapras", "Ditto", "Eevee", "Vaporeon", "Jolteon", "Flareon", "Porygon", "Omanyte", "Omastar", "Kabuto", "Kabutops", "Aerodactyl", "Snorlax", "Articuno", "Zapdos", "Moltres", "Dratini", "Dragonair", "Dragonite", "Mewtwo", "Mew" };}
```

# 🐮 Cow.java
## 🏹 Vector2, Vector3
**Simple 2D and 3D mathematical vectors. Typically, `Vector2` is used for vector math and `Vector3` is used to store colors.**
```java
class Vector2 {
    double x;
    double y;

    // constructors
    Vector2(); // (0.0, 0.0)
    Vector2(double x, double y); // (x, y)
    Vector2(Vector2 other); // (other.x, other.y)
    Vector2(double s); // (s, s)

    // arithmetic operators
    Vector2 plus(Vector2 other); // this + other
    Vector2 minus(Vector2 other); // this - other
    Vector2 times(double scalar); // scalar * this
    Vector2 dividedBy(double scalar); // (1.0 / scalar) * this

    // other non-static methods
    double length();
    double squaredLength(); // length * length
    Vector2 directionVector(); // unit vector pointing in same direction as this

    // static methods
    static double distanceBetween(Vector2 a, Vector2 b); // || b - a ||
    static Vector2 directionVectorFrom(Vector2 a, Vector2 b); // (b - a) / || b - a||

    // constants
    static final Vector2 right; // ( 1.0,  0.0)
    static final Vector2 left;  // (-1.0,  0.0)
    static final Vector2 up;    // ( 0.0,  1.0)
    static final Vector2 down;  // ( 0.0, -1.0)
}

class Vector3 {
    double x;
    double y;
    double z;

    // constructors
    Vector3(); // (0.0, 0.0, 0.0)
    Vector3(double x, double y, double z); // (x, y, z)
    Vector3(Vector3 other); // (other.x, other.y, other.z)
    Vector3(double s); // (s, s, s)

    // constants
    static final Vector3 red;
    static final Vector3 yellow;
    static final Vector3 green;
    static final Vector3 cyan;
    static final Vector3 blue;
    static final Vector3 magenta;
    static final Vector3 black;
    static final Vector3 gray;
    static final Vector3 white;

    // returns a color from a silly cyclic rainbow colormap
    // NOTE: t is wrapped to the internal [0.0, 1.0)
    static Vector3 rainbowSwirl(double t);
}
```

## 

## 🎨 App
**The App class makes it easy to write games and other interactive applications.**

```java
class App {
    // TODO
    App(...);

    // To run an App, create a new instance of it and call its run.
    // This method calls setup() and starts looping.
    void run();
    void run(...); // TODO

    // This method is called once before the app starts looping, and whenever the user presses 'R'.
    // It sets up (or resets) the app state.
    // You may optionally implement this method in the child class.
    void setup();

    // This method is called once per frame until the user presses 'Q'.
    // It updates the app state and draws everything.
    // You must implement this method in the child class.
    void loop();

    Vector2 mousePosition;
    boolean mousePressed;
    boolean mouseHeld;
    boolean mouseReleased;
}
```

### examples

```java
class Paint extends App {
    public static void main(String[] arguments) {
        new Paint().run();
    }
    void setup() {
    }
    void loop() {
    }
}
```
