```
     ___      .______      .______          ___   ____    ____     __       __       _______.___________.
    /   \     |   _  \     |   _  \        /   \  \   \  /   /    |  |     |  |     /       |           |
   /  ^  \    |  |_)  |    |  |_)  |      /  ^  \  \   \/   /     |  |     |  |    |   (----`---|  |----`
  /  /_\  \   |      /     |      /      /  /_\  \  \_    _/      |  |     |  |     \   \       |  |     
 /  _____  \  |  |\  \----.|  |\  \----./  _____  \   |  |        |  `----.|  | .----)   |      |  |     
/__/     \__\ | _| `._____|| _| `._____/__/     \__\  |__|        |_______||__| |_______/       |__|                                                                                                            
```
                                                                                                         

0. [Open the notes from class in a new tab (`Command` + click on Mac; `Ctrl` + click on Windows)](https://github.com/james-bern/CS136/wiki/Notes#notes-3)
1. Implement an array list called `CowArrayList` that stores `String`'s.
    * Brainstorm.
    * Implement one method at a time.
2.  Make `CowArrayList` **generic**, _i.e.,_ able to store any type. E.g., we can instantiate a `CowArrayList<String>` for storing `String`'s, a `CowArrayList<Vector2>` for storing `Vector2`'s, and so on.
3. Use a variety of `CowArrayList`'s to write a fun game.


<!-- _Note:_ This sequence of steps is just a rough guide. Don't forget to experiment and to follow your heart. -->

# Part 1: CowArrayList (String version)

## Brainstorm the Data Structure

First, we need to answer the question: _“How will users interact with our data structure?”_ Said another way: _“What public-facing methods and variables should our data structure have?”_

This is a tough question!

We can answer it by writing **usage code**, code that _uses_ the data structure we are going to write. _Note:_ We write usage code _before_ we start **implementing** a data structure, _i.e.,_ before we “code it up.”

I recommend writing this particular bit of usage code on a piece of paper or in a Sticky Notes app. This will make it easier for your to throw away. 🙂👍 As you write the usage code, remember to _**follow your heart**_. As Casey Muratori says, "[Imagine] how the [data structure] would work if it had no constraints on it whatsoever. If it was 'magical', as it were."

* What methods do you wish you could call?
* What do you wish those methods were named?
* What arguments do you wish those methods took?
* What order do you wish those arguments were in?

For reference, here is my brainstorming usage code, which messes about with an array list of strings:

```java
CowArrayList arrayList = new CowArrayList();
arrayList.add("Hello");
arrayList.add("World");
arrayList.insert(1, "Cruel");
arrayList.add(arrayList.get(0)); // NOTE: in C++, i would prefer arrayList[0]
System.out.println(arrayList); // [ Hello, Cruel, World, Hello, ]
```

### The brainstorming code gives us the following todo list:

* `CowArrayList() { ... }`
    * this is a **constructor**;  it gets called when we create a new instance of a class
* `public String toString() { ... }`
    * this is a special  method in Java that gets called when we `System.out.print` an instance of a class
* `void add(String element) { ... }`
* `void insert(int index, String element) { ... }`

## Implement the Data Structure
<!--It is ludicrously important that we _**implement and test one thing at a time**_.-->
<!--Unfortunately, our brainstorming usage code can’t really help us right now, because it uses ALL the functions. I recommend you throw away your brainstorming code (_**don’t comment it out; delete it**_)-->
<!-- We will repeat this sequence of steps until we’re done: -->

0. Start with a class that is empty except for a `public static void main(String[] args) { }`.
1. Decide what method you will implement and test next, but do NOT start coding it up yet. 
2. Add some code to the data structure’s `main()` that _uses_ the method (this is called **usage code**). Consider including:
    * Print statements (`System.out.println(...)`, `Cow.printArray(...)`, _etc._).
    * Comments saying what each print statement will print _if your implementation of the method is correct_. 
3. Actually code up the method. This code is called the **implementaion**.
4. Build and run the data structure’s `main()`, and carefully make sure that:
    * The method works correctly.
    * You didn’t mess up any other methods while implementing it.
    * _Note_: You may not be able to test everything yet; just do the best you can and then return to step (1). 

## Spoilers (for after you finish or if you get stuck)

### `class CowArrayList { ... }`

```java
class CowArrayList {

    public static void main(String[] args) {

    }
}
```

Before going any further, build and run your data structure’s `main()`.
The compiler will tell you where any errors are.

### `CowArrayList() { ... }`
#### Usage Code
Try writing the usage code yourself!--Here is my code for reference:
Try compiling!--The compile errors are like a mini TODO list :)
#### Implementation
Try writing the implementation yourself!--Here is my code for reference:
### `public String toString() { ... }`
While printing the internal array has worked for now, a user of our class should be able to just call `System.out.println(arrayList);` and see something reasonable.
#### Usage Code
#### Implementation


```java
class CowArrayList {
    int length;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 4;
        this.internalArray = new String[this.capacity];
    }

    void add(String element) {
        if (this.length == this.internalArray.length) { // internal array is full
            String[] newInternalArray = new String[2 * this.internalArray.length];
            for (int i = 0; i < this.length; ++i) {
                newInternalArray[i] = this.internalArray[i];
            }
            this.internalArray = newInternalArray;
        }
        this.internalArray[this.length++] = element;
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);    // 0    Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]

        // [ Bulbasaur, null, null, null, ]
        // [ Bulbasaur, Ivysaur, null, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, Charmeleon, null, null, null, ]
        // ...
        // [ Bulbasaur, ..., Blastoise, null, ..., null, ]
        for (int i = 0; i < 9; ++i) {
            arrayList.add(Cow.pokemon[i]);
            Cow.printArray(arrayList.internalArray);
        }

        System.out.println(arrayList.length);    // 9
    }
}
```




```
@TODO: insert@
```

```java
class CowArrayList<ElementType> {
    int length; // number of elements stored in array list
    int capacity; // length of the internal array
    ElementType[] array;

    @SuppressWarnings("unchecked")
    CowArrayList() {
        this.length = 0;
        this.capacity = 16;
        // NOTE: Java doesn't allow new ElementType[this.capacity]
        //       so we use this workaround
        this.array = (ElementType[]) new Object[this.capacity];
    }
}
```
## Use the Data Structure
