Optional Reading: https://caseymuratori.com/blog_0015

Let's experience how we might end up with a class and some functions.
# Writeup 

## First Things First: Write straightforward ode that Does 👏 The 👏 Thing

On the last homework, you implemented code that simulates a 1D cellular automaton.
If all went well, you ended up with "an extremely straightforward series of things happening."
Perhaps you had some comments like `// initialize`, `// update`, and `// draw`.
Or, perhaps your code was so straightforward you that didn't feel any comments were necessary at all. 🤷‍♂️

## Class Design: Write the Usage Code first.

Now let's imagine we want to simulate multiple automata.
Or maybe simulate an automaton partway, then maybe check its state, perhaps reset it, simulate it again, etc.
If we were to copy and paste our code from before, we might end up with a solution like this:

```java
asdf
```

We could do a buuunch of copy and paste, and maybe we should

We're going to take what may seem like a funny approach to implementing it.
First, I want you to pretend we already have.

Let's imagine we have a cool `Automaton1D` class that encapsulates the functionality we implemented on the last homework.


How would you *like* to use such a class?
Don't think about what is



```java
class Automaton1D {
    int[] state;

    Automaton1D(int numCells) {
    }

    void update() {
    }

    String toString() {
    }
}
```