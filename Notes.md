---
mono-font:Consolas
---
## asdf
## asdf
# notes 0
* 🐮 notes about the notes
* 🐮 building an running the code
* scope, ???

## how it works
❤️ _**Follow your heart.**_
☝️ _**Implement and test one thing at a time.**_
🛠️ _**Build and run early; build and run often.**_
🥇 _**Write the usage code first. —Casey Muratori**_

## NOTES
## 🐮 how to read emojis

* i use emoji annotations to help you read and study
    * 🐮 info only relevant inside the world of CS136
    * ☕ fun Java fact! (NOT relevant to C/C++)
        * “java” is another word for coffee
    * 🐍 comparison to Python
    * ☠ common misconception or potential source of bugs
    * ✨ optional but sparks joy
    * 🧪 question for you to experiment with
    * 💭 question for you to think about
    * 👀 spoilers/hints
    * ⏱ big O runtime
    * 🐘 big O space
    * 🙂👍 everything is going to be okay


## how to read abbreviations

* **abbreviations** (_aka_ shortened forms) can help us avoid cluttered sentences. _I.e.,_ abbreviations spark joy.
_E.g.,_

    * _**aka**_ means “also known as”
    * _**i.e.**_ means “in other words”
    * _**e.g.**_ means “for example”

* ☠️ abbreviations can also be super confusing, which is why I typically use `longDescriptiveVariableNames` and `longDescriptiveMethodNames()`

## 🐮 how to read code rosetta stones
* i often show different pieces of code that do the exact same thing (or at leash roughly the same thing) in order to…
    * relate new concepts to old concepts
    * compare and contrast different implementations, _e.g._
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

## 🐮 how to read step-by-step diffs
* to show you the step-by-step process by which i write code, i will use something called a **diff**, which shows us the “difference” between two files
    * i will basically always be diffing the code at the current step with the code at the previous step, _i.e._,
```diff
+ this line of code was just added
- this line of code was just deleted
this line of code was already here last step and is still here now
```
<!-- * ☠️ however, this is just one particular use case of a diff, which is the more general  idea of comparing two files -->

## whitespace
* Java doesn't care about whitespace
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
    * in Java, a scope is define by a pair of curly braces `OUTSIDE_SCOPE { INSIDE_SCOPE } OUTSIDE_SCOPE`

## ☕️ 🐮 printing stuff

## ☕️ hello world

TODO class Main; break is down

## primitives
* in Java, **primitive types** include **boolean**, **char**, **int**, and **double**

## objects
* an **object** (_aka_ **instance of a class**)
* special objects include **String**’s and arrays
* typical objects include  **ArrayList**


## ☠️ ☕️ testing if two things are equal
* testing if two things "are equal to each other" is tricky in Java
    * to test if two primitives have exactly the same value, use `(intA == intB)`
    * to test if two `double`’s have _approximately_ the same value, use, _e.g.,_ `(Math.abs(doubleA - doubleB) < 0.0001)`
    * to test if two objects have the same contents, use `(stringA.equals(stringB))`

## 🦉 testing if n things are equal

## %

## !
* the unary **not** operator flips the value of a boolean
    * 🐍 Python’s equivalent operator is `not`

## testing inequality
* 
    * `(!(intA == intB))` —> ‘(intA != intB)`

## &&

## ||

## ==

## `equals(...)`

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
         ++i;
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
    if (skipThisIteration(i)) { continue; }

    ...
}
```

</td>
<td>

```java
for (int i = 0; i < n; ++i) {
    if (!skipThisIteration(i)) {
        ...
    }
}
```

</td>
</tr>
</table>    



## ☕️ String

<table>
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



## list

* the [**list**](https://en.wikipedia.org/wiki/List_(abstract_data_type)) (_aka_ sequence) abstract data type is an ordered collection of elements
  * the word **ordered** means that a list has a 0th ("zeroth") element, a 1st ("first") element, and so on
    * _e.g.,_ imagine a `List<String> list;` that stores the sequence of elements `"How", "Now", "Brown", "Cow"`. Calling `list.get(2)` should return `"Brown"`, which is `list`'s 2nd element
    * ☠️ ordered does NOT mean the same thing as sorted

# notes 3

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
  * `internalArray` equal to a new array with length equal to some starting capacity, _e.g.,_ 4

## `void add(ElementType element) { ... }`
* to **add** (_aka_ **append**, **push back**) an element to an array list...
    * if the internal array is full...
         * create a new array that is two times the length of the current internal array
         * copy the elements of the current internal array over into the new array
         * update the array list’s internal array reference to refer to the new array
    * write the element to the first available empty slot in the internal array
    * increment the array list’s length

* ⏱ adding an element to an array list has worst-case runtime of $\mathcal{O}(n)$ and amortized worst-case runtime of $\mathcal{O}(1)$

## `void insert(int index, ElementType element) { ... }`
* to **insert** an element to an array list such that it has a given index...
    * if the internal array is full...
         * create a new array that is two times the length of the current internal array
         * copy the elements of the current internal array over into the new array
         * update the array list’s internal array reference to refer to the new array
    * make room for the element you are inserting by moving all elements to the right of the `index`-th element, including the `index`-th element, one slot to the right
        * 👀 you will want to iterate from right to left so you don’t overwrite the contents of the internal array
    * write the element to the `index`-th slot in the internal array
    * increment the array list’s length

* 👀 `insert` is more general than `add`; `add` can be implemented by just calling `this.insert(this.length, element);`
* 💭🧪 how can the above algorithm be made more efficient? give it a try!
