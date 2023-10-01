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

    // constructor
    // NOTE: please use a starting capacity of 1
    Tut04() {

    }

    // get element at given index
    String get(int index) {
        return null;
    }

    // append element to the back of the list
    void add(String element) {

    }

    // insert element so it has given index in the list
    void add(int index, String element) {

    } 


    // remove element at given index
    void remove(int index) {

    }

    // special function called automatically by System.out.println
    // i am having it print the empty slots (null's) so you can see what's going on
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