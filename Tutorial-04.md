**Part 1: Implement an array list from scratch.**

```java
// Today, you will implement Tut04, a simple array list.
// It is very similar to Java's ArrayList<ElementType>,
// except that is NOT generic; it can only store String's.

import java.util.*;

class Tut04 {  

    private String[] privateArray; 
    private int numberOfElementsActuallyStoredInPrivateArray; // NOTE: Feel free to rename.

    public int size() {
        return numberOfElementsActuallyStoredInPrivateArray;
    };


    Tut04() {
        // TODO: construct new array list with starting capacity of 1
    }

    String get(int index) {
        // TODO: get element at given index
        return null;
    }

    void add(String element) {
        // TODO: append element to the back of the list

    }

    void add(int index, String element) {
        // TODO: insert element so it has given index in the list
    } 

    void remove(int index) {
        // TODO: remove element at given index
    }


    // special function called automatically by System.out.println
    // NOTE: unlike the toString() function in Java's ArrayList<ElementType>,
    //       this function prints the empty slots (null's)
    //       so you can see what's happening under the hood
    public String toString() {
        return Arrays.toString(privateArray);
    }

    public static void main(String[] arguments) {
        Tut04 list = new Tut04();
        System.out.println(list); // [null]
        list.add("Hello");
        System.out.println(list); // [Hello]
        list.add("World");
        System.out.println(list); // [Hello, World]
        list.add(1, "Cruel");
        System.out.println(list); // [Hello, Cruel, World, null]
        list.remove(0);
        System.out.println(list.size()); // 2
        System.out.println(list); // [Cruel, World, null, null]
                                  // NOTE: [Cruel, World, World, null] also okay if size() was 2
    }
} 
```

**Part 2: Use your array list.**

Give your array list a new function called `void repeatElements(int numRepeats);`
If `list` currently contains elements `["Blango", "Sproot", "Sparket"]`, calling `list.repeatElements(3)` should cause it to contain `["Blango", "Blango", "Blango", "Sproot", "Sproot", "Sproot", "Sparket", "Sparket", "Sparket"]`.

Try to solve this problem only using `get(...)` and `add(...)` from the previous part.
