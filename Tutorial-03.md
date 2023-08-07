Optional Reading: https://caseymuratori.com/blog_0015

Let's experience how we might end up with a class and some functions.
# Writeup 

## First Things First: Write straightforward code that 👏 Does 👏 The 👏 Thing

On the last homework, you implemented code that simulates a 1D cellular automaton.
If all went well, you ended up with "an extremely straightforward series of things happening."

Perhaps you had some comments like `// initialize`, `// update`, and `// draw`.
Or, perhaps your code was so straightforward you that didn't feel any comments were necessary at all. 🤷‍♂️

## Class Design: Write the Usage Code first.

Now let's imagine we want to simulate multiple automata, one named Paul and one named Carl.
They have different lengths, and we'll simulate them for a different number of generations.
If we were to copy and paste our code from before, we might end up with a solution like this:

```java
// init carl
int[] carl = new int[79];
carl[carl.length  / 2] = 1;
int[] carlWorkArray = new int[carl.length];

// init paul
int[] paul = new int[53];
paul[paul.length  / 2] = 1;
int[] paulWorkArray = new int[paul.length];

// simulate carl
for (int generation = 0; generation < 16; ++generation) {
    { // print carl
        String string = "";
        for (int i = 0; i < carl.length; ++i) {
            if (carl[i] == 0) {
                string += ' ';
            } else {
                string += 'X';
            }
        }
        System.out.println(string);
    }

    { // update carl
        // build carlWorkArray
        for (int i = 1; i < carl.length - 1; ++i) {
            int count = carl[i - 1] + carl[i] + carl[i + 1];
            if (count == 1) {
                carlWorkArray[i] = 1;
            } else {
                carlWorkArray[i] = 0;
            }
        }

        // carl <- carlWorkArray
        for (int i = 0; i < carl.length; ++i) carl[i] = carlWorkArray[i];
    }
}

// simulate paul
for (int generation = 0; generation < 24; ++generation) {
    { // print paul
        String string = "";
        for (int i = 0; i < paul.length; ++i) {
            if (paul[i] == 0) {
                string += ' ';
            } else {
                string += 'X';
            }
        }
        System.out.println(string);
    }

    { // update paul
        // build paulWorkArray
        for (int i = 1; i < paul.length - 1; ++i) {
            int count = paul[i - 1] + paul[i] + paul[i + 1];
            if (count == 1) {
                paulWorkArray[i] = 1;
            } else {
                paulWorkArray[i] = 0;
            }
        }

        // paul <- paulWorkArray
        for (int i = 0; i < carl.length; ++i) paul[i] = paulWorkArray[i];
    }
}
```

This approach would work, but it also feels a bit scary.
This solution is "fragile."
If we want to change how we print the automata, for example, we have to make changes in two different places.
And as we keep adding automata, our code is going to get huge and repetitive.
Additionally, there's a rather terrifying potential for typos (and resulting hard-to-find bugs).
E.g., in the code above I wrote `for (int i = 0; i < carl.length; ++i) paul[i] = paulWorkArray[i];` which is wrong bad very bad.
But it's hard to see typos like that in giant blobs of repeated code.

The trick is to pull the repeated code out into functions (and, in Java, we'll typically structure those functions and the data they operate on into a class.)

So, let's imagine we have a cool `Automaton1D` class that encapsulates the functionality we implemented on the last homework.
How would you *like* to use such a class?
Perhaps...like this?

```java
Automaton1D carl = new Automaton1D(79);
Automaton1D paul = new Automaton1D(53);
for (int generation = 0; generation < 16; ++generation) {
    carl.print();
    carl.step();
}
for (int generation = 0; generation < 24; ++generation) {
    paul.print();
    paul.step();
}
```

Or, if we wanted to wrap things up further (probably not necessary in this case, but c'est la vie), maybe like this?


```java
Automaton1D carl = new Automaton1D(79);
Automaton1D paul = new Automaton1D(53);
carl.simulate(16);
paul.simulate(24);
```

That seems nice!
Per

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