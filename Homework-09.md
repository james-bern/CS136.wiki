![image](https://github.com/james-bern/CS136/assets/5091875/1340af26-bc4e-4204-ae87-bfa59c34eb82)

![image](https://github.com/james-bern/CS136/assets/5091875/e8b57910-2c8c-4aec-b60e-ea3dce2d09f8)

# README
## Drawing Pictures
* ✨ Drawing pictures will be very helpful for this lab. Give it a shot!
    * Especially if you can't figure out why your code doesn't work. :)

## Overview
* Let's implement some fundamental linked list functions!
    * They're like little puzzles :)
    * Goal: Get you comfortable working with linked lists and get warmed up for trees next week. 🌞🌴

## Coding Tips
* A while loop can be a good way to iterate through a linked list.
    * Here is just one example; there are many variations, for example `(curr.next != null)` vs. `(curr != null)`.
        ```java
         Node curr = head; // the "current node" (node we are currently considering)
         while (curr != null) {
            ...
            curr = curr.next;
        }
         ```
    * It can also be useful to keep track of other nodes (previous node; next node).
         ```java
         Node prev = null; // the previous node
         Node curr = head; // the current node
         while (...) {
            ...
            prev = curr;
            curr = curr.next;
        }
        ```
* Our linked list is empty (has zero elements) if its head is null.
    * Sometimes, it makes sense to treat the empty list as a special case at the very top of a function.
        ```java
        ... foo(...) {
             if (head == null) {
                 ...
                 return ...;
            }
            ...
        }
        ```


# Specification
* **To get a A:**
    * ✅ Implement all  functions marked with TODO's, one at a time, in order, testing as you go.
        * ✨ `main()` currently calls `runAutograder()`, which runs a basic grading script.
        * 🚨 Do NOT try to implement all the functions at once. Build and run early; build and run often. 🙂👍
        * 🚨 Don't move on until you are confident the function you are currently implementing works perfectly. 🙂👍
    * ✅ Handle obviously invalid input using assert's.
        * ✨ For example, what if the user calls `get(7)` on a list with only 5 elements?
            * 🚨 You should NOT need to call a `size()` function or store a `size` instance variable to handle this.
        * 🚨 The grading script doesn't check whether you've handled invalid input, but you still have to do it. 💪
    * ✅ Take time to "clean up your code." Your implementations should make sense to programmers who aren't you!
        * ✅ If anything is still (even a little bit) unclear, add a comment!
    * ✅ Add additional documentation to the comments above the functions you implement. Other programmers should be able to use your functions without having to read the implementation.
        * ✅ Note the big O runtime.
        * ✅ Explain any ambiguity/edge-cases that the user of the function should be aware of.
        * ✅ Be concise and clear. (What would YOU want to read?)
        * ✨ Here is an example of documentation that would get an A.
            ```java
            // Get the number of elements in the list.
            // If the list is empty, this function returns 0.
            // Runtime: O(n)
            int size() {
                int result = 0;
                Node curr = head;
                while (curr != null) {
                    ++result;
                    curr = curr.next;
                }
                return result;
            }
            ```


* **To get an S:**
    * ✅ Extend `toString()` to work for circular lists. (Do something similar to what Python does when you print a list that contains a reference to itself. Document your decisions in the comment above `toString()`.)
        * 🚨 Do NOT call `isCircular()` inside of `toString()`.
            * ✅🚨 You MUST write a simple test case to prove your code actually works (printing a circular list is fine; see comment in Starter Code). 🙂👍

    * ✅ In a new file, repeat the entire homework for a doubly-linked list.
        * ✅ Each `LinkedList2` should have a `Node2 tail` in addition to a `Node2 head`.
        * ✅ Each `Node2` should have a `Node2 prev` in addition to a `Node2 next`.
        * ✅ `add(value)` should be replaced with `addFront(value)` and `addBack(value)`
        * ✅ Your implementation should be efficient (though first, just make it work).
            * ✅ For example, `add(index, value)` should start from either `head` or `tail` depending on which is closer to `index`.
                * ✨ To make this work efficiently, each `LinkedList2` will need an `int size;` that says how many elements are in the list. Functions that change the size of the list will also be responsible for updating `size`. 
        * ✅🚨 You MUST write test cases that prove your code actually works. 🙂👍
            * ✨ Perhaps test walking forward from the head AND walking backward from the tail?



# Submission Instructions
* Put the output of `runAutograder()` in a comment at the top of your code file.
* Above the output of grade (at the very top), self-grade your homework and according to this scale.
    * **an A** is all functions working **and documented** perfectly
    * **a B** is 1 function not working or documented perfectly
    * **a C** is >=2 functions not working or documented perfectly)
* Notes
    * 🚨 **You must follow these instructions this in order to receive points.**
    * This is a block comment:
        ```java
        /*
        lorem
        ipsum
        dolor
        */
        ```
* **Upload** your code file to GradeScope by the due date.
* Go over your code with Jim or a Grading TA in Lab.


# Starter Code
```java
```