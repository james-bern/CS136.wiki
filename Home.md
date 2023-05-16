# ☕ Cow.java
## 🏗 buildAndRun

I ship a tiny, cross-platform build script that clears your terminal, builds all *.java files in the current directory, runs the main method in a class of your choice, and then cleans up after itself after the Java program terminates (deletes all *.class files).

Please use this script! It will protect you from, e.g., forgetting to build before you run.
* **Windows:** in cmd, call `buildAndRun.bat NameOfClassWhoseMainYouWantToRun`
* **Mac:** in zsh or bash, call `source buildAndRun.bat NameOfClassWhoseMainYouWantToRun`
   * **alternative (recommended):** call `./buildAndRun.bat NameOfClassWhoseMainYouWantToRun`, provided that you have previously called `chmod +x buildAndRun.bat` to make the build script _exectuable_

**Note:** Please get used to pressing the `Tab` key so you don't have to type out an entire filename. E.g., instead of typing `buildAndRun.bat`, instead type `b` and then press `Tab`. Additionally, your terminal has a history, which you can access by pressing the up arrow key. To rerun the command you just ran, you can press the up arrow key once and then press `Enter`.

**Note:** For convenience, the build script considers `buildAndRun.bat Tetris` and `buildAndRun.bat Tetris.java` to be equivalent. The second version is more amenable to tab completion. E.g., I might type `b`, then press `Tab`, then type `Space`, then type `T`, then press `Tab`, and then finally press `Enter`. (That is unless I had recently run this same command, in which case I would press the up arrow key as many times as necessary, followed by `Enter`.)


## 👩‍🔬 math
* inclusive
* exclusive

## 🐄 Cow
```c
Cow.print(array);
```

## 🅰️ array
```c
class Element[] {
    int length;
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
```c
class String {
    int length();
    char charAt(int index);
    String substring(int beginIndexInclusive, int endIndexExclusive);
}
```

```c
String string = "lorem ipsum dolor";
System.out.println(string);
```

## 💪 Vector (stretchy buffer, dynamic array)
```c
class Vector<Element> {
    int size();
    void add(Element element);
    Element get(int index);
    boolean removeElement(Element element);
    void removeElementAt(int index);
}
```

```c
Vector<Integer> vector = new Vector<Integer>();
vector.add(3);
vector.add(9);
vector.add(81);

System.out.println(vector); // [3, 9, 81]

vector.removeElement(3);

System.out.println(vector); // [9, 81]

vector.removeElementAt(0);

System.out.println(vector); // [81]
```

## 🗺 HashMap (hash table)
```c
class HashMap<Key, Value> {
    void put(Key key, Value value);
    Value get(Key key);
    int size();

    Set<Key> keySet(); // for (Key key : hashMap.keySet()) { ... }
}
```

```c
HashMap<String, Integer> map = new HashMap<String, Integer>();
map.put("Ekans", 23);
map.put("Arbok", 24);
map.put("Jigglypuff", -1);
map.put("Jigglypuff", 39);

System.out.println(map.get("Jigglypuff")); // 39

System.out.println(map.get("Ash Ketchum")); // null

System.out.print("{ ");
for (String key : map.keySet()) {
    System.out.print("(" + key + ", " + map.get(key) + "), ");
}
System.out.println("}");
```


### safe
To compile/build a file Main.java, we can call ```javac Main.java``` from the command line. This will create a file Main.class. To run Main.class, we can call ```java Main``` from the command line.

To do both in a single command, we can call ```javac Main.java && java Main```.
