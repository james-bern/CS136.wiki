![image](https://github.com/james-bern/CS136/assets/5091875/20502cdb-4ba5-49c5-8cb4-39bacc282ce3)

<img width="560" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/e13fc7d7-a343-426a-9e7d-b8056964fcc0">

# README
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
        if (head == null) {
            ...
            return ...;
        }
        ```


# Specification
* **To get a A:**
    * ✅ Implement all  functions marked with TODO's, one at a time, in order, testing as you go.
        * ✨ `main()` calls `grade()`, which runs a grading script.
        * 🚨 Do NOT try to implement all the functions at once. Build and run early; build and run often. 🙂👍
        * 🚨 Don't move on to the next function until you are confident the one you are currently on works perfectly. 🙂👍
    * ✅ Add additional documentation to the comment above each of the functions you implement.
        * ✅ Make sure all edge-cases are explained.
        * ✅ Add the big O runtime.
        * ✅ Be concise and clear. (What would YOU want to read?)
        * ✨ Here is an example of a "perfectly" documented function:
            ```java
            // Get the number of elements in the list.
            // Returns 0 if the list is empty.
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
 Handle invalid input/edge-cases where appropriate and document your design decisions (in comments above the relevant functions.)
    * ✅ Take time to "clean up your code" so it makes sense to a reader.
        * 🚨 If anything is (even a little bit) unclear, add a comment!

* **To get an S:**
    * ✅ Extend `toString()` to work for circular lists. (Do something similar to what Python does when you print a list that contains a reference to itself. Document your decisions in the comment above `toString()`.)
        * 🚨 Do NOT call `isCircular()` inside of `toString()`.
            * ✅🚨 You MUST write a simple test case to prove your code actually works (printing a circular list is fine; see comment in Starter Code). 🙂👍

    * ✅ In a new file, repeat the entire homework for a doubly-linked list.
        * ✅ Each `List2` should have a `Node2 tail` in addition to a `Node2 head`.
        * ✅ Each `Node2` should have a `Node2 prev` in addition to a `Node2 next`.
        * ✅ `add(value)` should be replaced with `addFront(value)` and `addBack(value)`
        * ✅ Your implementation should be efficient (though first, just make it work).
            * ✅ For example, `add(index, value)` should start from either `head` or `tail` depending on which is closer to `index`.
                * ✨ To make this work efficiently, each `List2` will need an `int size;` that says how many elements are in the list. Functions that change the size of the list will also be responsible for updating `size`. 
        * ✅🚨 You MUST write test cases that prove your code actually works. 🙂👍
            * ✨ Perhaps test walking forward from the head AND walking backward from the tail?



# Submission Instructions
* Put the output of `grade()` in a comment at the top of your code file. Self-grade your homework according to this scale (an A is all functions working **and documented** perfectly, a B is 1 function not working or documented perfectly, a C is >=2 functions not working or documented perfectly) and put this above grade.
    * 🚨 **You must do this in order to receive points.**
    * This is how you do a block comment in Java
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
class HW08 {

    static class Node {
        String value; // the actual data stored on the node
        Node next; // a reference (link) to the next node in the list (chain)

        Node(String value) {
            this.value = value;
            this.next = null;
        }

        public String toString() { return value; }
    }


    static class LinkedList {
        // The head of the list.
        // head being null means the list is empty.
        Node head;

        // Construct a list from a String of the form "Abe -> Ben -> Cam".
        // For this example input, constructor is equivalent to:
        //    head = new Token("Abe");
        //    head.next = new Token("Ben");
        //    head.next.next = new Token("Cam");
        LinkedList(String _string) {
            String[] array = _tokenize(_string);
            head = null;
            if (array.length > 0) {
                head = new Node(array[0]);
                Node curr = head;
                for (int i = 1; i < array.length; ++i) {
                    curr.next = new Node(array[i]);
                    curr = curr.next;
                }
            }
        }

        // Get the list as a String of the form "Abe -> Ben -> Cam".
        public String toString() {
            if (head == null) return "null";
            String result = head.toString();
            Node curr = head;
            while (curr.next != null) {
                result += " -> ";
                result += curr.next;
                curr = curr.next;
            }
            return result;
        }

        // HELPER FUNCTIONS (USED BY grade()) //////////////////////////////////////////

        // Compare the list to a String of the form "Abe -> Ben -> Cam".
        void _grade(String _string) {
            String[] array = _tokenize(_string);
            boolean isCorrect;
            if (array == null) {
                isCorrect = (head == null);
            } else {
                isCorrect = true;
                int currIndex = 0;
                Node prev = null;
                Node curr = head;
                while (curr != null) {
                    if (currIndex >= array.length) break;
                    isCorrect &= (array[currIndex++].equals(curr.value));
                    curr = curr.next;
                }
                isCorrect &= (currIndex == array.length);
            }
            _gradeHelper(isCorrect, this.toString(), _string);
        }

        static void _grade(String studentAnswer, String correctAnswer) {
            _gradeHelper(correctAnswer.equals(studentAnswer), studentAnswer, correctAnswer);
        }

        static void _grade(boolean studentAnswer, boolean correctAnswer) {
            _gradeHelper(studentAnswer == correctAnswer, "" + studentAnswer, "" + correctAnswer);
        }

        static void _gradeHelper(boolean isCorrect, String studentAnswer, String correctAnswer) {
            System.out.print(isCorrect ? "[+] " : "[-] ");
            System.out.print(studentAnswer);
            if (!isCorrect) System.err.print(" (EXPECTED: " + correctAnswer + ")");
            System.out.println();
        }

        // Helper function.
        // Converts "Abe -> Ben -> Cam" to ["Abe", "Ben", "Cam"].
        static String[] _tokenize(String _string) {
            if (_string == null) return null;
            String[] result = _string.split("->");
            for (int i = 0; i < result.length; ++i) result[i] = result[i].trim();
            return result;
        }

        // FUNCTIONS FOR YOU TO IMPLEMENT :D ///////////////////////////////////////////

        // Get the value of the node with this index.
        // TODO: Do something reasonable if index not valid and document it here.
        //       (Replace this TODO with your documentation.)
        String get(int index) {
            // TODO

            return null;
        }

        // Add a node with the given value to the end of the list.
        // If head is null, the new node becomes the head.
        void add(String value) {
            // TODO

        }

        // Remove the first node in the list that has the given value.
        // NOTE: Make sure you use stringA.equals(stringB) to compare String's.
        //       for example, curr.value.equals(target)
        void remove(String value) {
            Node prev = null;
            Node curr = head;
            // TODO

        }

        // Insert a node with the given value ito the list so that it has the given index.
        void add(int index, String value) {
            // TODO

        }

        // Reverse the list in place.
        // The old tail becomes the new head.
        // A list with 0 or 1 elements is not changed.
        // HINT: Consider prev, curr, and next
        void reverse() {
            // TODO

        }

        // Get whether the list is circular (references form a loop).
        boolean isCircular() {
            // TODO

            return false;
        }
    }


    public static void main(String[] arguments) {
        // NOTE: Feel free to write your own little tests in main!
        //       Just make sure you pass the autograder before you submit.

        // LinkedList list = new LinkedList("Abe -> Ben");
        // System.out.println(list);

        grade();
    }


    // Run a full grading script.
    static void grade() {
        System.out.println("\n-- RUNNING AUTOGRADER --\n");

        LinkedList list = new LinkedList("Abe -> Ben");

        LinkedList._grade(list.get(0), "Abe");
        LinkedList._grade(list.get(1), "Ben");

        System.out.println();

        /**/                list._grade("Abe -> Ben");
        list.add("Cam");    list._grade("Abe -> Ben -> Cam");
        list.add("Dan");    list._grade("Abe -> Ben -> Cam -> Dan");
        list.remove("Cam"); list._grade("Abe -> Ben -> Dan");
        list.remove("Dan"); list._grade("Abe -> Ben");
        list.remove("Abe"); list._grade("Ben");
        list.remove("Ben"); list._grade(null);

        System.out.println();

        list = new LinkedList("Gus -> Ivy");
        /**/                list._grade("Gus -> Ivy");
        list.add(1, "Hal"); list._grade("Gus -> Hal -> Ivy");
        list.add(3, "Jax"); list._grade("Gus -> Hal -> Ivy -> Jax");
        list.add(0, "Fid"); list._grade("Fid -> Gus -> Hal -> Ivy -> Jax");
        list.reverse();     list._grade("Jax -> Ivy -> Hal -> Gus -> Fid");

        System.out.println();

        list.head = null;
        /**/                list._grade(null);
        list.reverse();     list._grade(null); // Reversing an empty list does nothing.
        list.add("Zeb");    list._grade("Zeb");

        System.out.println();

        list = new LinkedList("Abe");               LinkedList._grade(list.isCircular(), false);
        list = new LinkedList("Abe -> Ben -> Cam"); LinkedList._grade(list.isCircular(), false);
        list.head.next.next.next = list.head;       LinkedList._grade(list.isCircular(), true);

        // System.out.println(list);
    }

}
```