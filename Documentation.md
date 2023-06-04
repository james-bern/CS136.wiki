
# 🐮 CS136 Stuff
## 🦇 buildAndRun.bat

A tiny, cross-platform build script that clears your terminal, builds all *.java files in the current directory, runs the main method in a class of your choice, and deletes all *.class files when it's done.

Please use this script! It will protect you from all sorts of weirdness, e.g., forgetting to build before you run.
* **Mac:** in zsh or bash, call `source buildAndRun.bat NameOfClassWhoseMainYouWantToRun`
   * **alternative (recommended):** call `./buildAndRun.bat NameOfClassWhoseMainYouWantToRun`, provided that you have previously called `chmod +x buildAndRun.bat` to make the build script _exectuable_
* **Windows:** in cmd, call `buildAndRun.bat NameOfClassWhoseMainYouWantToRun`

**Note:** Please get used to pressing the `Tab` key so you don't have to type out an entire filename. E.g., instead of typing `buildAndRun.bat`, instead type `b` and then press `Tab`. Additionally, your terminal has a history, which you can access by pressing the up arrow key. To rerun the command you just ran, you can press the up arrow key once and then press `Enter`.

**Note:** For convenience, the build script does NOT care whether you add the `.java` extension, _e.g._, `buildAndRun.bat Tetris` and `buildAndRun.bat Tetris.java` are equivalent. The second version is more amenable to tab completion; e.g., I might type `b`, then press `Tab`, then type `Space`, then type `T`, then press `Tab`, and then finally press `Enter`.

## 🐄 Cow
**The Cow class provides some useful static methods and cute static variables.**
```java
class Cow {
    // Crashes the program if b is false.
    // Super duper useful! Use this!
    void ASSERT(boolean b);

    // Prints the actual contents of an array.
    // ☠️ If array is generic AND member of another class, crashes in horrifying fashion.
    static void printArray(ElementType[] array);

    // Returns a random double.
    // FORNOW: Always starts with the same random seed.
    static double randomDouble();

    // TODO static Scanner fileScanner

    // Names of all 151 Pokemon.
    static String[] pokemon;
}
```

### examples

```java
Cow.ASSERT(2 + 2 == 5);
```

```java
for (int i = 0; i < Cow.pokemon.length; ++i) {
    System.out.println(i + ": " + Cow.pokemon[i]); 
} 
```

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
    //
    // e.g.
    //
    // class Paint extends App {
    //     public static void main(String[] arguments) {
    //         new Paint().run();
    //     }
    //     
    //     void setup() { ... }
    //     void loop() { ... }
    //
    // }
    //
```


# ☕️ core Java stuff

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
Cow.print(array);
```

```c
int[] array = new int[8];
for (int i = 0; i < array.length; ++i) {
    array[i] = i;
}
Cow.print(array);
```

```c
int[] array = { 1, 2, 3, 4, 5 };

System.out.print("before being reversed: ");
Cow.print(array);

for (int i = 0; i < array.length / 2; ++i) {
    int j = (array.length - 1) - i;
    int tmp = array[i];
    array[i] = array[j];
    array[j] = tmp;
}

System.out.print(" after being reversed: ");
Cow.print(array);
```

## 🧵 String
**Internally, this is pretty much just an array of characters.**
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
**An automatically-expanding array, aka a stretchy buffer, dynamic array, vector, ... Internally, this is pretty much just an array.**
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
**A dictionary (similar to Python or Lua's dictionary). Internally, this is a very fancy array.**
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


### safe
To compile/build a file Main.java, we can call ```javac Main.java``` from the command line. This will create a file Main.class. To run Main.class, we can call ```java Main``` from the command line.

To do both in a single command, we can call ```javac Main.java && java Main```.
