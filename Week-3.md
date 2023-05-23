❤️ _**Follow your heart.**_

☝️ _**Implement and test one thing at a time.**_

🛠️ _**Build and run early; build and run often.**_

🥇 _**Write the usage code first. —Casey Muratori**_

# notes

These notes summarize the relavent slides from class.

If you are ready to begin the Homework, click the link in the dropdown menu to the right.

## about these notes

* ☕ fun Java fact!
* 🐍 comparison to Python
* ❤ follow your heart (no one right answer)
* ☠ danger (common misconception or potential source of bugs)
* ⏱ runtime
* 🐘 space

<table>
<tr><td>a piece of code</td><td>equivalent code</td><td>equivalent code</td><td>equivalent code</td></tr>
<tr>
<td>

```java
boolean isEven;
if (i % 2 == 0) {
    isEven = true;
} else if (i % 2 != 0) {
    isEven = false;
}

if (isEven) {
     ...
}
```

</td>
<td>

```java
boolean isEven;
if (i % 2 == 0) {
    isEven = true;
} else {
    isEven = false;
}

if (isEven) {
     ...
}
```

</td>
<td>

```java
boolean isEven = (i % 2 == 0);

if (isEven) {
     ...
}
```

</td>
<td>

```java
if (i % 2 == 0) {
     ...
}
```

</td>
</tr>
</table>

## whitespace
* ☕ Java doesn't care about whitespace
    * however, you should!--in order to make your code readable (by you), i recommend...
        * using whitespace consistently throughout your code
        * making sure matching curly braces should "line up"


<table>
<tr><td>sparks joy</td><td>sparks joy</td><td>does not spark joy</td></tr>
<tr>
<td>

```java
for (int i = 0; i < 10; ++i) {
    if (i % 3 == 0) {
        System.out.println("fizz");
    }
}
```

</td>
<td>

```java
for (int i = 0; i < 10; ++i)
{
    if (i % 3 == 0)
    {
        System.out.println("fizz");
    }
}
```

</td>
<td>
    
```java
for(inti = 0; i     
<10;

++i)
         {
    if (i   % 3==0)
        {
 System.out.println(
"fizz"
);}}
```

</td>
</tr>
</table>

## scope (curly braces)
* a **scope** is a region of code in which variables live
    * ☕ in Java, a scope is define by a pair of curly braces `OUTSIDE_SCOPE { INSIDE_SCOPE } OUTSIDE_SCOPE`

## %

## !
* the unary **not** operator flips the value of a boolean
    * 🐍 Python’s equivalent operator is `not`

## &&

## ||

## ==

## `equals(…)`

## +=, -=, *=, /=

<table>
<tr>
<td>

```java
a += b;
```

</td>
<td>

```java
a = a + b;
```

</td>
<tr>
<td>

```java
a -= b;
```

</td>
<td>

```java
a = a - b;
```

</td>
</tr>
<tr>
<td>

```java
a *= b;
```

</td>
<td>

```java
a = a * b;
```

</td>
<tr>
<td>

```java
a /= b;
```

</td>
<td>

```java
a = a / b;
```

</td>
</tr>
</table>

## increment
* **increment** means to increase the value of something by one
    * the **pre-increment** `++i` increments `i` and returns the new value of `i`
    * the **post-increment** `i++` increments `i` and returns the old value of `i`
    * _note:_ in a typical for loop, there is absolutely no difference between pre- and post-increment, _i.e.,_ `for (int i = 0; i < n; ++i)` is exactly the same as `for (int i = 0; i < n; i++)`

<table>
<tr><td>

`++`

</td><td>

`+=`

</td><td>

`=`

</td></tr>
<tr>
<td>

```java
j = ++i;
```

</td>
<td>

```java
i += 1;
j = i;
```

</td>
<td>

```java
i = i + 1;
j = i;
```

</tr>
<tr>
<td>

```java
j = i++;
```

</td>
<td>

```java
j = i;
i += 1;
```

</td>
<td>

```java
j = i;
i = i + 1;
```

</td>
</tr>
</table>

## `if`
* TODO

## `else`
* TODO

## ☠ `switch-case`
* TODO

## `while`
* a **while loop**  is often a convenient alternative to a `goto`
    * _note:_ Java doesn't actually let you use `goto`'s

<table>
<tr><td>while loop</td><td>goto</td></tr>
<tr>
<td>

```java
while (keepGoing()) {
    ...
}
```

</td>
<td>
    
```C
// NOTE: not valid Java

loop:
if (keepGoing()) {
    ...
    goto loop;
}
```

</td>
</tr>
</table>

## do-while
* a **do-while loop**  is occasionally useful

<table>
<tr><td>do-while loop</td><td>while loop</td><td>goto</td></tr>
<tr>
<td>

```java
do {
    ...
} while (notDone());
```

</td>
<td>

```java
while (true) {
    ...
    
    if (!notDone()) { break; }
}
```

</td>
<td>
    
```C
// NOTE: not valid Java

loop:
{
    ...
}
if (notDone()) { goto loop; }
```

</td>
</tr>
</table>

## `for`
* a **for loop** is often a convenient alternative to a while loop
    * 🐍 compared to Python's for loop, Java's for loop is quite flexible
<table>
<tr>
<td> for loop </td> <td> equivalent while loop (assuming `continue` isn’t used)</td>
</tr>
<tr>
<td>
    
```java
for (A; B; C) {
    ...
}
```

</td>
<td>
    
```java
{
    A;
    while (B) {
         ...
         C;
    }
}
```

</td>
</tr>
<tr>
<td>
    
```java
for (int i = 0; i < n; ++i) {
    ...
}
```

</td>
<td>
    
```java
{
    int i = 0;
    while (i < n) {
         ...
         ++i;
    }
}
```

</td>
</tr>
<tr>
<td>

```java
for (int j = n - 1, i = 0; i < n; j = i++) {
    ...
}
```

</td>
<td>

```java
{
    int j = n - 1;
    int i = 0;
    while (i < n) {
        ...
        j = i++;
    }
}
```

</td>
</tr>
<tr>
<td>

```java
for (double a = 10.0; a > 1.01; a = Math.sqrt(a)) {
    ...
}
```

</td>
<td>

```java
{
    double a = 10.0;
    while (a > 1.01) {
        ...
        a = Math.sqrt(a);
    }
}
```

</td>
</tr>
<tr>
<td>

```java
for (;;) {
    ...
}
```

</td>
<td>

```java
while (true) {
    ...
}
```

</td>
</tr>
<tr>
<td>

```java
for (int i = 0; ((i < array.length) && (array[i] != null)); ++i) {
    ...
}
```

</td>
<td>

```java
{
    int i = 0;
    while ((i < array.length) && (array[i] != null)) {
         ...
    }
}
```

</td>
</tr>
</table>

## for-each

* a **for-each loop** can be convenient for iterating over an array, ArrayList, or other "iterable"
    * 🐍 Java's for-each loop acts the same as Python's for loop

<table>
<tr><td>for-each loop</td><td>for loop</td></tr>
<tr>
<td>

```java
String[] array = { "How", "Now", "Brown", "Cow" };
for (String element : foo) {
    ...
}
```

</td>
<td>
    
```java
String[] array = { "How", "Now", "Brown", "Cow" };
for (int i = 0; i < array.length; ++i) {
    String element = array[i];
    ...
}
```

</td>
</tr>
</table>

## break

* `break` breaks out of a loop

<table>
<tr><td>with break</td><td>without break</td></tr>
<tr>
<td>

```java
while (true) {
    if (!keepGoing()) { break; }

    ...
}
```

</td>
<td>

```java
while (keepGoing()) {
    ...
}
```

</td>
</tr>
<tr>
<td>

```java
bool found = false;
for (int i = 0; i < n; ++i) {
    if (array[i] == target) {
        found = true;
        break;
    }
}
```

</td>
<td>

```java
// NOTE: not valid Java

bool found = false;
for (int i = 0; i < n; ++i) {
    if (array[i] == target) {
        found = true;
        goto after_loop;
    }
}
after_loop:
```

</td>
</tr>
</table>

## continue

* `continue` continues to the next iteration of a loop

<table>
<tr><td>with continue</td><td>without continue</td></tr>
<tr>
<td>

```java
for (int i = 0; i < n; ++i) {
    if (skipThisElement(array[i])) { continue; }

    ...
}
```

</td>
<td>

```java
for (int i = 0; i < n; ++i) {
    if (!skipThisElement(array[i])) {
        ...
    }
}
```

</td>
</tr>
</table>    



---
---
---
* *the for loop and while loop versions are exactly the same except for how they treat `continue`


## String

<table>
<tr><td>with continue</td><td>without continue</td></tr>
<tr>
<td>

```java
String foo() {
    return “Hello World”;
}
```

</td>
<td>

```java
String foo() {
    String result = “Hello World”;
    return result;
}
```

</td>
</tr>
</table>    

## new

## this.*

## abbreviations

* **abbreviations** (_aka_ shortened forms) can help us avoid cluttered sentences. _I.e.,_ abbreviations spark joy.
_E.g.,_

    * _**aka**_ means “also known as”
    * _**i.e.**_ means “in other words”
    * _**e.g.**_ means “for example”

* ☠️ abbreviations can also be super confusing, which is why I typically use `longDescriptiveVariableNames` and `longDescriptiveMethodNames()`

## list

* the [**list**](https://en.wikipedia.org/wiki/List_(abstract_data_type)) (_aka_ sequence) abstract data type is an ordered collection of elements
  * the word **ordered** means that a list has a 0th ("zeroth") element, a 1st ("first") element, and so on
    * _e.g.,_ imagine a `List<String> list;` that stores the sequence of elements `"How", "Now", "Brown", "Cow"`. Calling `list.get(2)` should return `"Brown"`, which is `list`'s 2nd element
    * ☠️ ordered does NOT mean the same thing as sorted

## array list

* the [**array list**](https://en.wikipedia.org/wiki/Dynamic_array) (_aka_ dynamic array, stretchy buffer, **vector**) data structure implements the list abstract data type using an array
  * an array list's **length** is the number of elements stored inside it
  * an array list stores its elements inside of an array, which I call its “internal array”
  * an array list's **capacity** is the length of this internal array
  * ☠️ an array list's length is NOT the same thing as its capacity
    * _e.g.,_ imagine an array list that is currently storing 3 `String`'s in an internal `String[]` of length 8. This array list has length 3 and capacity 8. Its internal array might be `[ "Blango", "Sproot", "Sparket", null, null, null, null, null, ]`, where the `null` “elements” are empty slots in the internal array. There are $8-3=5$ empty slots
  * ☠️ even though "vector" is another name for array list, it is NOT related to the [vector from math and physics](https://en.wikipedia.org/wiki/Vector_(mathematics_and_physics))

## `ArrayList() { ... }`

* a new array list should have...
  * `length` equal to 0
  * `capacity` equal to some starting capacity, _e.g.,_ 4
  * `internalArray` equal to a new array with length equal to the starting capacity

## `void add(ElementType element) { ... }`
* to **add** (_aka_ **append**, **push back**) an element to an array list…
    * if the internal array is full…
         * create a new array that is two times the length of the current internal array
             * this new array will become the array list’s new internal array
         * copy the elements of the current internal array over into the new array
         * update the array list’s internal array reference to refer to the new array
         * double the array list’s capacity
    * write the element to the first available empty slot in the internal array
    * increment the array list’s length

* ⏱ adding an element to an array list has worst-case runtime of $\mathcal{O}(n)$ and amortized worst-case runtime of $\mathcal{O}(1)$
## `void insert(int index, ElementType element) { ... }`


# Homework

* We will implement an array list called `CowArrayList` that stores `String`'s.
    * First we will brainstorm.
    * Then we will implement a version that stores `String`'s.
    * Finally, I will show you how to make it **generic**, _i.e.,_ able to store any type. E.g., we can instantiate a `CowArrayList<String>` for storing `String`'s, a `CowArrayList<Vector2>` for storing `Vector2`'s, and so on.
* We will use a variety of `CowArrayList`'s to write a fun game.

## Brainstorm the Data Structure

First, we need to answer the question: “How will users interact with our data structure?”

Said another way: “What public-facing methods and variables should our data structure have?”

This is a tough question!

We can answer it by writing **usage code**, code that _uses_ the data structure we are going to write.

_Note:_ We write usage code _before_ we start **implementing** a data structure, _i.e.,_ before we “code it up.”

I recommend writing this particular bit of usage code on a piece of paper or in a Sticky Notes app. This will make it easier for your to throw away. :)

❤️ As you write the usage code, remember to _**follow your heart**_.
As Casey Muratori says, "[Imagine] how the [data structure] would work if it had no constraints on it whatsoever. If it was “magical”, as it were."

* What methods do you want to be able to call?
* What do you want those methods to be named?
* What arguments should these methods take?
* What order do you want those arguments to be in?

Here is my usage code:

```java
TODO
```

I chose TODO

## Implement and Test the Data Structure

### Implementation Philosophy: One thing at a time

<!--It is ludicrously important that we _**implement and test one thing at a time**_.-->
<!--Unfortunately, our brainstorming usage code can’t really help us right now, because it uses ALL the functions. I recommend you throw away your brainstorming code (_**don’t comment it out; delete it**_)-->
We will repeat this sequence of steps until we’re done:

1. Decide what method you will implement and test next, but do NOT start implementing it yet. 
2. Add some code to the data structure’s `main()` that _uses_ the method (this is called **usage code**). Consider including:
    * Print statements (`System.out.println(…)`, `Cow.printArray(…)`, _etc._).
    * Comments saying what each print statement will print _if your implementation of the method is correct_. 
3. Implement the method.
4. Build and run the data structure’s `main()`, and carefully make sure that:
    * The method works correctly.
    * You didn’t mess up any other methods while implementing it.

You may not be able to test everything yet; just do the best you can and then return to step (1). 

_Note:_ This sequence of steps is just a rough guide. Don't forget to experiment and to follow your heart.


### TODO list

The brainstorming step gives us a list of methods we need to implement. My list of methods is NOT necessarily "correct" or "the best design."

* `CowArrayList() { … }`
    * `CowArrayList()` is a **constructor.**  It gets called automatically when we create a new CowArrayList instance, _e.g.,_ `CowArrayList arrayList = new CowArrayList();`
* `public String toString() { … }`
    * **`toString()`** is a special  method in Java that gets called automatically when print an instance of a class, _e.g.,_ `System.out.println(arrayList);`

### Getting started

Let's start our implementation with a nice empty class:

```java
class CowArrayList {

    public static void main(String[] args) {

    }
}
```

When I say empty, I mean EMPTY. I haven’t even included a constructor yet. 

Before we go any further:

0. Build and run your data structure’s `main()`. If you made any typos, let’s find and fix them now. The compiler will tell you exactly what line they’re on.

### CowArrayList() { ... }
#### Usage Code
Try writing the usage code yourself!--Here is my code for reference:
```java
class CowArrayList {

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);   // 0
        System.out.println(arrayList.capacity); // 4
    }
}
```

Try compiling!--The compile errors are like a mini TODO list :D
#### Implementation
Try writing the implementation code yourself!--Here is my code for reference:
```java
class CowArrayList {
    int length;
    int capacity;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 4;
        this.internalArray = new String[this.capacity];
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);    // 0
        System.out.println(arrayList.capacity);  // 4
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
    }
}
```
* ☕️ Java's actual ArrayList uses 10 as its starting capacity.
* ☕️ Instance variables are automatically zero-initialized in Java, so our constructor does NOT actually need to include the line `this.length = 0;`.
* ☕️ The use of `this` is only actually required when there is ambiguity. In the above code, there is no ambiguity, so the line `this.capacity = 4;` could also be written as `capacity = 4;`

### void add(String element) { ... }
#### Usage Code
Try writing the usage code yourself!--Here is my code for reference:
```java
class CowArrayList {
    int length;
    int capacity;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 4;
        this.internalArray = new String[this.capacity];
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);    // 0
        System.out.println(arrayList.capacity);  // 4
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]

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
        System.out.println(arrayList.capacity);  // 16
    }
}
```
Try compiling!--The compile errors are like a mini TODO list :D
#### Implementation
Try writing the implementation yourself!--Here is my code for reference:
```java
class CowArrayList {
    int length;
    int capacity;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 4;
        this.internalArray = new String[this.capacity];
    }

    void add(String element) {
        if (this.length == this.capacity) { // internal array is full
            this.capacity *= 2;
            String[] newInternalArray = new String[this.capacity];
            for (int i = 0; i < this.length; ++i) {
                newInternalArray[i] = this.internalArray[i];
            }
            this.internalArray = newInternalArray;
        }
        this.internalArray[this.length++] = element;
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);    // 0
        System.out.println(arrayList.capacity);  // 4
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]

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
        System.out.println(arrayList.capacity);  // 16
    }
}
```
### public String toString() { ... }
While printing the internal array has worked for now, a user of our class should be able to just call `System.out.println(arrayList);` and see something reasonable.
#### Usage Code
#### Implementation





---
---
---
---
---
---
---
---
---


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
