![image](https://github.com/james-bern/CS136/assets/5091875/a03f1929-30b5-49f6-a696-73d03f3d0d9e)

# README
## Overview
* In this homework, you will implement some fun linked list functions.
    * They're like mini puzzles!

# Specification
* **To get a A:**
    * ✅ Implement all  functions marked with TODO's, one at a time, in order, checking against the expected output as you go.
        * 🚨 Be sure to check against the sample output in main().
        * 🚨 Do NOT try to implement all the functions at once. Build and run early; build and run often. 🙂👍
        * 🚨 Don't move on to the next function until you are confident the one you are currently on works perfectly. 🙂👍 

* **To get an S:**
    * ✅ In a new file, repeat the entire homework for a doubly-linked list. You MUST write test cases that prove your code actually works (and that you didn't just change the body of print to have <-> instead of -> 🙂👍



# Submission Instructions
* Put the output of main in a comment at the top of your code file.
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
// Before you start, run the starter code! Check out the sample outut in main!
// Read through the starter code (including the LinkedList constructor) until it makes sense.
// Work it out on paper! Ask questions!
class HW08 {

    // SinglyLinkedListNode
    static class Node {
        String value; // the actual data stored on the node
        Node next; // a reference (link) to the next node in the list (chain)

        Node(String value) {
            this.value = value;
            this.next = null; // NOTE: This line is unnecessary; Java already automatically set this.next to null.
        }

        public String toString() { return value; }
    }


    // SinglyLinkedList
    static class LinkedList {
        // The head of the list.
        // head being null means the list is empty.
        Node head;

        // Constructs linked list
        // array[0] -> array[1] -> ... -> array[array.length - 1]
        // 
        // head = new Node(array[0]);
        // head.next = new Node(array[1]);
        // head.next.next = new Node(array[2]);
        // head.next.next.next = new Node(array[3]);
        // ...
        LinkedList(String[] array) {
            head = null; // NOTE: This line is unnecessary; Java already automatically set this.head to null.
            if (array.length > 0) {
                head = new Node(array[0]);
                Node curr = head;
                for (int i = 1; i < array.length; ++i) {
                    curr.next = new Node(array[i]);
                    curr = curr.next;
                }
            }
        }

        // Get the number of elements in the list.
        // The size of an empty list is zero.
        // You should NEVER need to call this function in any of the other functions you write.
        // Don't do it! :)
        int size() {
            int result = 0;
            // TODO

            return result;
        }

        // Prints: head -> ... -> tail (including a newline at the end)
        // If head is null, this function should print: null (including a newline at the end)
        // NOTE: See usage code in main for expected output.
        void print() {
            // TODO

        }

        // Add a node with the given value to the end of the list.
        // If head is null, the new node becomes the head.
        //
        // NOTE: This special case is mostly a warmup.
        //       After you have finished the assignment,
        //       you can replace the body of this function with
        //       a single call to the more general add(index, value).
        void add(String value) {
            // TODO

        }

        // Removes the first node in the list that has the target value.
        // NOTE: Make sure you use stringA.equals(stringB) to compare String's.
        //       for example, curr.value.equals(target)
        void removeByValue(String target) {
            Node prev = null; // previous node
            Node curr = head; // current node

            // TODO

        }

        // Insert a node with the given value ito the list so that it has the given index.
        void add(int index, String value) {
            // TODO

        }

        // Reverse the list.
        // The old tail becomes the new head.
        // A list with 0 or 1 elements is not changed.
        // NOTE: This can be solved in ~10 lines.
        void reverse() {
            // TODO

        }
    }


    public static void main(String[] arguments) {
        // 3
        // Abe -> Ben -> Cam
        // Abe -> Ben -> Cam -> Dan
        // Abe -> Ben -> Dan
        // Abe -> Ben
        // Ben
        // null
        LinkedList list = new LinkedList(new String[]{ "Abe", "Ben", "Cam" });
        System.out.println(list.size()); // There are 3 nodes in the list.
        list.print();
        list.add("Dan");           list.print(); // Dan gets added to the end.
        list.removeByValue("Cam"); list.print();
        list.removeByValue("Dan"); list.print();
        list.removeByValue("Abe"); list.print();
        list.removeByValue("Ben"); list.print();

        // null
        // Guy
        // Guy -> Hal
        // Guy -> Hal -> Ivy
        // Guy -> Hal -> Ivy -> Kay
        // Guy -> Hal -> Ivy -> Jax -> Kay
        // Eve -> Hal -> Ivy -> Jax -> Kay
        // Eve -> Fin -> Hal -> Ivy -> Jax -> Kay
        list.head = null;   list.print();
        list.add("Guy");    list.print(); // Gus is added to the empty list.
        list.add("Hal");    list.print();
        list.add("Ivy");    list.print();
        list.add("Kay");    list.print();
        list.add(3, "Jax"); list.print(); // Jax's index is now 3.
        list.add(0, "Eve"); list.print(); // Eve's index is now 0.
        list.add(1, "Fin"); list.print(); // Fin's index is now 1.

        // null
        // 0
        // Lex
        list.head = null;
        list.print();
        System.out.println(list.size());
        list.add(0, "Lex");        list.print(); // special case: adding to an empty list

        // Wes -> Xao -> Yee -> Zeb
        // Zeb -> Yee -> Xao -> Wes
        list = new LinkedList(new String[]{ "Wes", "Xao", "Yee", "Zeb" });
        list.print();
        list.reverse(); list.print();

        // null
        // null
        // Vee
        // Vee
        list.head = null;
        list.print();
        list.reverse();  list.print(); // Reversing an empty list does nothing.
        list.add("Vee"); list.print();
        list.reverse();  list.print(); // Reversing a list with only one element does nothing. 
    }

}
```