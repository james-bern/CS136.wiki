![](https://i.pinimg.com/736x/91/68/b0/9168b043446d2416eff860cceafb8e11.jpg)

<img width="483" alt="image" src="https://github.com/user-attachments/assets/b9e899fe-79e2-45f9-8f3b-786f4fe6c469">

# README

## Java

## Math

### Distance Formula
* The **distance** between two points $\mathbf{a} = {(a_x, a_y)}$ and $\mathbf{b} = {(b_x, b_y)}$ is $\sqrt{{\Delta_x}^2 + {\Delta_y}^2}$, where $\Delta_x = a_x - b_x$ and $\Delta_y = a_y - b_y$
    * NOTE: The distance is "the length of the line segment connecting the two points"

<!-- In vector notation, the distance between points $\mathbf{a}$ and $\mathbf{b}$ is $\sqrt{\sum_i{(a_i - b_i)}^2}$ -->
### Circle
* A **circle** has center $\mathbf{c} = {(c_x, c_y)}$ and radius $r$
    * NOTE: The circle is "the set of all points that are distance $r$ from point $\mathbf{c}$"

### ["Juice It Or Lose It" (Simple Tweening)](https://youtu.be/Fy0aCDmgnxg?feature=shared&t=150)
* A simple way to **tween** (smoothly move) some number `x` to a `target` is to (repeatedly) use this update: `x += 0.1 * (target - x)`
    * Note that `x + (target - x)  -->  target`
    * In other words, if we add `(target - x)` to `x`, we get all the way to the target
    * If instead, we add `0.1 * (target - x)`, we move 10% of the way to the `target`
    * If `x` is far away from the `target`, it will move quickly; as it gets closer it will slow down
* NOTE: See the linked video for a more fun explanation.


# Reference
- **NOTE:** To help you understand what’s going on, I’m showing you when I press keys and click the mouse (key pops up in top left; gray ring pops up around mouse); this is NOT something you need to do in your code

![out](https://github.com/user-attachments/assets/82528948-423d-41b3-acfc-dd6c32a57bbf)


# TODO's
* A-
    * If the mouse is inside the circle, color it `RED`; otherwise `BLUE`
    * User can move the circle using WASD
        * Holding `W` should move the circle up
        * Holding `A` should move the circle left
        * Holding `S` should move the circle down
        * Holding `D` should move the circle right
    * User can change the circle's radius using the number keys
        * Pressing `0` should make the radius $0.0$
        * Pressing `1` should make the radius $10.0$
        * Pressing `2` should make the radius $20.0$
        * ...
        * Pressing `9` should make the radius $90.0$
    * Pressing `P` should make the circle start chasing the mouse (app is "playing"); pressing `P` again should make the circle stop (app is "paused").
    * Draw the appropriate play and pause symbols (⏯️) in the lower left corner
* A
    * User can redraw the circle
        * Clicking the first time should pick the new center
        * Clicking a second time should pick the new radius
        * While the user is redrawing the circle (after they've clicked the first time, but before they've clicked the second time), a preview of the circle should be drawn in `PURPLE`
        * NOTE: The circle should NOT chase you while the user is redrawing it, even if the app is playing
    * While the user is redrawing the circle, draw the appropriate `...` symbol in the lower left corner
* A+
    * Implement a version of [Pong](https://youtu.be/it0sf4CMDeM?feature=shared&t=23) that builds on top of what you've done so far.

# NOTE's
- Handle the number keys with a for loop and some arithmetic. Do NOT have 10 separate if statements.

# Starter Code
```java
class HW01 extends Cow {

	// Returns the distance between points (x1, y1) and (x2, y2)
	static double getDistance(double x1, double y1, double x2, double y2) {
		// TODO
		return 0.0;
	}

	public static void main(String[] arguments) {
		double x = 128.0;
		double y = 128.0;
		double radius = 10.0;

		canvasConfig(0.0, 0.0, 256.0, 256.0);
		while (beginFrame()) {
			// TODO
			drawCircle(x, y, radius, ORANGE);
		}
	}
	
}
```

# 👀 Hints
<details><summary>What does <code>canvasConfig(0.0, 0.0, 256.0, 256.0)</code> mean?</summary>

This means the lower-left corner of the canvas will be $(0, 0)$ and the upper-right corner will be $(256, 256)$.
</details>

<details><summary>What state should I store?</summary>
Here are the variables above my while loop:

```java
// A-
double x = 128.0;
double y = 128.0;
double radius = 10.0;
boolean playing = false;

// A
double xNext = 0.0;
double yNext = 0.0;
double radiusNext = 0.0;
boolean waitingForSecondClick = false;
```
</details>

<details><summary>How do I convert <code>7</code> to <code>'7'</code>?</summary>

```java
int i = 7;
char c = '0' + i; // '7'
```
</details>

<details><summary>Can this be done inside a for loop?</summary>

Yes!

```java
for (int i = 0; i < 10; ++i) {
    char c = '0' + i; // '0', '1', '2', ..., '9'
}
```
</details>

---
---
---











<!--
## Control Flow in Java

Control flow refers to the order in which individual statements, instructions, or function calls are executed or evaluated in a program. In Java, control flow is managed using various loops and conditional statements. We'll cover the three most common ways of managing control flow: `if` statements, `for` loops, and `while` loops.

### If Statements

An `if` statement allows you to execute a block of code only when a specific condition is met. Here's an example:

```java
int i = 4;  // initialize i
if (i == 3) {  // check if i is equal to 3
    System.out.println("i is 3");  // if i is equal to 3, print this message
} else if (i == 4) {  // check if i is equal to 4
    System.out.println("i is 4");  // if i is equal to 4, print this message
} else {  // runs only if none of the above conditions are true
    System.out.println("i is neither 3 nor 4");  // prints this message if no other conditions were met
}
System.out.println("All done.");
```

In this `if-else` block, different messages are printed depending on the value of `i`. 

#### How an If Statement Works

An `if` statement consists of two main parts: a **condition** and a **body**.

1. **Condition**: The condition is the expression that the `if` statement evaluates. If it resolves to `true`, the associated block of code (the body) is executed.
    - Example: `i == 3` checks if `i` equals 3. If this is `true`, the body of the `if` statement runs.
    - If the condition is `false`, the code inside the body is skipped, and the program checks any subsequent `else if` or `else` statements.

2. **Body**: This is the block of code inside the curly braces `{}` that runs when the condition is `true`.
    - Example: The body of the first `if` statement is `System.out.println("i is 3");`.

If none of the conditions in an `if-else` block are `true`, the `else` block (if present) is executed as a fallback.

#### Example with Explanation

Let's break down the example:

```java
int i = 4;  // initialize i

if (i == 3) {  // check if i is equal to 3 (resolves to false)
    System.out.println("i is 3");  // since the condition was false this body is skipped
} else if (i == 4) {  // checks if i is equal to 4 (resolves to true)
    System.out.println("i is 4");  // since i equals 4 this line runs
} else {  // since the second condition was true, this block is skipped
    System.out.println("i is neither 3 nor 4");  // this line does not run
}
System.out.println("All done.");  // this line runs after the if-else block completes
```

**⚠️ WARNING:** In an `if-else` block, once a condition evaluates to `true`, all following `else if` and `else` blocks are skipped, even if their conditions are also `true`.

- Example: In the following code, the second `else if` condition checks if `i == 3` again, but it will never execute because the first `if` condition already evaluated to `true`.

```java
int i = 3;

if (i == 3) {
    System.out.println("wow1");  // this will print because i equals 3
} else if (i == 3) {  // this condition is true, but will be skipped
    System.out.println("wow2");  // this line will never be reached
}
```

### For Loops

A `for` loop allows you to repeat a block of code a specific number of times. Here’s an example:

```java
for (int i = 0; i < 10; i++) {
    System.out.println(i); // prints the current value of i
}
System.out.println("All done"); // prints when the loop finishes
```

In this `for` loop, the numbers 0 to 9 are printed, followed by "All done."

#### How a For Loop Works

A `for` loop consists of three main parts, separated by semicolons `;`:

1. **Initialization**: This is where you define and initialize a loop control variable.
   - Example: `int i = 0;` sets `i` to 0 before the loop starts.

2. **Condition**: Before each iteration, the loop checks this condition.
   - Example: `i < 10` checks if `i` is less than 10.
     - If `true`, the loop body (the code inside the braces `{}`) executes.
     - If `false`, the loop exits, and the program moves on.

3. **Update**: After each iteration, the loop updates the control variable.
   - Example: `i++` increases `i` by 1 after every loop iteration.

This cycle—**checking the condition, executing the body, and updating the variable**—continues repeatedly until the condition becomes `false`, at which point the loop exits.

**⚠️ WARNING:** If the condition never becomes `false`, the loop will run indefinitely, causing an infinite loop.

### While Loops

A `while` loop is similar to a `for` loop but is more flexible. It keeps executing as long as its condition remains `true`. Here’s an example:

```java
int i = 0; // initializes i
while (i < 10) {
    System.out.println(i); // prints the current value of i
    i++; // increments i
}
System.out.println("All done"); // prints when the loop finishes
```

In this `while` loop, the numbers 0 to 9 are printed, followed by "All done."

#### How a While Loop Works

1. **Initialization**: You usually initialize a variable before the loop.
   - Example: `int i = 0;` sets `i` to 0.

2. **Condition**: The loop checks this condition before each iteration.
   - Example: `i < 10` checks if `i` is less than 10.
     - If `true`, the loop executes.
     - If `false`, the loop exits.

3. **Body**: The code inside the braces `{}` runs on each iteration.

Just like in a `for` loop, this cycle—**checking the condition, executing the body, and updating (if necessary)**—continues until the condition becomes `false` and the loop exits.

**⚠️ WARNING:** Just like in a `for` loop, if the condition never becomes `false`, the loop will continue forever.
-->

<!--
* if you are looking for how to get things from the cow API it is very helpful to know how to search the file. This is a very important skill as you will often be given code that you did not write and will need to understand and use it yourself.
    * on mac press `⌘` + `F` and then type the phrase you are looking for (mouse, draw, etc.)
    * on windows press `ctrl` + `F`
    * I recommend only using functions that don't have an underscore before them as they are built for students to use, only use underscore functions if you feel confident and understand that the app may break
-->
