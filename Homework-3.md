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

# Warmup

## array copy

## 

# Tutorial

Let's implement a generic array list together.

Our goals are to:
1. Get more comfortable coding something up from scratch
1. Deeply understand array lists

Here is an accompanying video version of this tutorial (click image). I imagine most students will prefer watching this video to reading the writeup below. I recommend you do both :)

_Note: The first time through, I recommend you code along with me, and do exactly what I do._
_After that, try redoing the implementation from scratch on your own. You may need to do it multiple times until you can do it comfortably. This is okay; just keep trying! :)_

<div align="left">
      <a  href="https://www.youtube.com/embed/QO9M2AoJ4SU?rel=0">
         <img src="https://img.youtube.com/vi/QO9M2AoJ4SU/0.jpg" style="width:100%;">
      </a>
</div>

## Motivation

In programming, sometimes we want to store a bunch of things, but we don’t know how many things we’ll need to store ahead if time. Or, perhaps the number of things we need to store changes over time.

We need a (variable-size) list. 

An array list is a fabulous, general-purpose way of implementing a list.

<!-- _E.g.,_ C++’s `std::vector` and Python’s `list` are both array lists. -->

Let's implement our own array list in Java. 🙂👍

## Brainstorm the Data Structure

First, we need to answer the question: _“How will users interact with our data structure?”_ Said another way: _“What public-facing methods and variables should our data structure have?”_

This is a tough question!

We can answer it by writing **usage code**, code that _uses_ the data structure we are going to write. _Note:_ We write usage code _before_ we start **implementing** a data structure, _i.e.,_ before we “code it up.”

I recommend writing this particular bit of usage code on a piece of paper or in a Sticky Notes app. This will make it easier for your to throw away. 🙂👍 As you write the usage code, remember to _**follow your heart**_. As Casey Muratori says, "[Imagine] how the [data structure] would work if it had no constraints on it whatsoever. If it was 'magical', as it were."

* What methods do you wish you could call?
* What do you wish those methods were named?
* What arguments do you wish those methods took?
* What order do you wish those arguments were in?

### For reference, here is my brainstorming usage code:

```java
CowArrayList arrayList = new CowArrayList();
arrayList.add("Hello");
arrayList.add("World");
arrayList.insert(1, "Cruel");
arrayList.add(arrayList.get(0)); // NOTE: in C++, i might prefer arrayList[0]
System.out.println(arrayList); // [ Hello, Cruel, World, Hello, ]
arrayList.removeElementAt(2);
System.out.println(arrayList); // [ Hello, Cruel, Hello, ]
```

### My brainstorming code gives me the following todo list:

* `CowArrayList() { ... }`
    * this **constructor** gets called automatically when we create a new instance of `CowArrayList`
* `public String toString() { ... }`
    * the **`toString()`** method gets called automatically when we `System.out.println` an instance of `CowArrayList`
* `void add(String element) { ... }`
* `void insert(int index, String element) { ... }`
* `void removeElementAt(int index) { ... }`

## Implement the Data Structure
One thing at a time!

0. Start with a class that is empty except for a `public static void main(String[] args) { }`.
1. Decide what method you will implement and test next, but do NOT start coding it up yet. 
2. Add some code to the data structure’s `main()` that _uses_ the method (this is called **usage code**). Consider including:
    * Print statements (`System.out.println(...)`, `Cow.printArray(...)`, _etc._).
    * Comments saying what each print statement will print _if your implementation of the method is correct_. 
3. Actually code up the method. This code is called the **implementaion**.
4. Build and run the data structure’s `main()`, and carefully make sure that:
    * The method works correctly.
    * You didn’t mess up any other methods while implementing it.
    * _Note_: You may not be able to test everything yet; just do the best you can and then return to step 1. 

## 👀 Walkthrough

After each step, I build and run my data structure’s `main()`. The compiler is (usually) your friend!
* If I just wrote usage code -- the compiler will tell me what to implement next 🙂👍 
* If I just wrote implementation -- the compiler will tell me where my typos are 🙂👍

Go compiler go!

### `class CowArrayList { ... }`

```diff
+ class CowArrayList {
+     public static void main(String[] args) {
+     }
+ }
```

### `CowArrayList() { ... }`
```diff
class CowArrayList {
    public static void main(String[] args) {
+       CowArrayList arrayList = new CowArrayList();
+       System.out.println(arrayList.length); // 0
+       Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
    }
}
```
```diff
class CowArrayList {
+   int length;
+   String[] internalArray;
+   CowArrayList() {
+       this.length = 0;
+       this.internalArray = new String[4];
+   }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length); // 0
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
    }
}
```
### `public String toString() { ... }`
### `String get(int index) { ... }`
### `void add(String element) { ... }`
### `void insert(int index, String element) { ... }`
### `void removeElementAt(int index) { ... }`


```java
class CowArrayList {

    int length; // number of elements stored in array list
    String[] internalArray; // length of this internal array is array list's capacity

    CowArrayList() {
        this.length = 0;
        this.internalArray = new String[4];
    }

    public String toString() {
        String result = "< ";
        for (int i = 0; i < length; ++i) {
            result += this.get(i) + ", ";
        }
        result += ">";
        return result;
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
# Part 2: `CowArrayList<ElementType>`

    * Make `CowArrayList` **generic**, _i.e.,_ able to store any type. E.g., we can instantiate a `CowArrayList<String>` for storing `String`'s, a `CowArrayList<Vector2>` for storing `Vector2`'s, and so on.

```java
class CowArrayList<ElementType> {
    int length; // number of elements stored in array list
    ElementType[] internalArray; // capacity is length of this internal array

    @SuppressWarnings("unchecked")
    CowArrayList() {
        this.length = 0;
        // NOTE: Java doesn't allow new ElementType[this.capacity], so
        //       we use a workaround (make array of Object's and cast)
        this.array = (ElementType[]) new Object[this.capacity];
    }

    ...

    void add(ElementType element) { ... }

    ...
}
```

# Project

## Guidelines

* You must use `drawLine(...)` to draw.
* You can use whatever array list implementation you want.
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
        System.out.println("Press R to run setup() again.");
    }

    void loop() {
        if (mousePressed) { System.out.println("Mouse Pressed"); }
        if (mouseHeld) { System.out.println("Mouse Held"); }
        drawLine(new Vector2(0.0, 0.0), mousePosition, new Vector3(1.0, 1.0, 1.0));
    }
}
```


