![image](https://github.com/james-bern/CS136/assets/5091875/1340af26-bc4e-4204-ae87-bfa59c34eb82)

![image](https://github.com/james-bern/CS136/assets/5091875/e8b57910-2c8c-4aec-b60e-ea3dce2d09f8)

# README (Before Lab)

## Notes
### What is a Trie?
* A trie is a special kind of tree, where each node corresponds to a letter.
    * A trie stores a bunch of words (a **vocabulary**) in a really interesting way.
        * Each node has a single letter (except for the root node, which is blank).
        * Each node also has a boolean that says whether it corresponds to the last letter in a word ("terminates" the word).
            * If this boolean is true, then we say the node is a **terminal** node.
        * We can read a word out of a trie by following a path down from the root to a terminal node.

* Here is an example:
    * Terminal nodes are colored cyan (greenish-blue).
    * The trie stores these words: `[a, app, apple, awe, ban, banana, id]`

        ![image](https://github.com/james-bern/CS136/assets/5091875/4d7490d8-2ff7-4f39-a747-0a416e6e9c9c)

### the Node class in the Starter Code
* Each instance of the Node class contains an array of references to its `children` and a `boolean isLastLetterInWord`.
    * `Node[] children` is constructed to have 26 elements (corresponding to `'a'`, `'b'`, ..., `'z'` in order)
    * **It might seem weird at first, but our `Node` class does NOT actually store its own letter!**
        * Instead, a node's letter is *implicit* in its index in its parent's array of children (see below).

* We will sometimes need to go convert between a letter index (`0`, `1`, ..., `25`) and a letter (`'a'`, `'b'`, ..., `'z'`). Here is how:
    * `int letterIndex = letter - 'a';`
        * `0  <--letterIndex from letter--  'a'`
        * `1  <--letterIndex from letter--  'b'`
        * ...
    * `char letter = (char)('a' + letterIndex);`
        * **Note:** `(char)(...)` is a **cast**. In order to assign the result of `'a' + letterIndex` to `letter`, we have to cast it from an `int` to a `char`.
        * `'a'  <--letter from letterIndex--  0`
        * `'b'  <--letter from letterIndex--  1`
        * ...

## Complete Example


# Specification
* **To get a A:**
    * ✅ 
        * 🚨
* **To get an S, do 1+ of these options...**
    * ✅ Make the output of `Trie`'s `draw()` function easier to read. The tree should be more or less centered (instead of smooshed to the left).
        * ✅ Explain your approach in a comment at the top of your code.
        * 🚨 Your approach should work reasonably well for a bunch of examples, not just this one.
            * 🚨 Do NOT worry about matching the picture below exactly; it is just for inspiration.
                ![S](https://github.com/james-bern/CS136/assets/5091875/e1af5cea-13d5-417e-b06e-1ac18fe93225)

    * ✅ Implement the Optional Extensions from [last year's version of the homework](https://williams-cs.github.io/cs136-s23-www/assets/labs/lab8/README.html).
        * Feel free to temporarily comment out `trie.draw()`.
        * Also feel free to create a copy of your file HW09S.java and remove all the Cow.java stuff.

# Submission Instructions
* Put the output of `runAutograder()` in a comment at the top of your code file.

# Starter Code
1. Grab an updated [Cow.java](https://github.com/james-bern/CS136/blob/main/Cow.java) (please replace your current version; all my updates should be backwards compatible.)
1. Create a new file called `HW09.java` and copy and paste the starter code below inside.
1. Open both `Cow.java` and `HW09.java` in DrJava
1. Click on `HW09.java`
1. `Compile` and `Run`
## HW09.java
```java
```