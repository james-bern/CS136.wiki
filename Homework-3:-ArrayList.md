# Homework 3: ArrayList

## A. Reading

A [**list**](https://en.wikipedia.org/wiki/List_(abstract_data_type)) (aka a sequence) is an ordered collection of elements.

* The word **ordered** here means that a list has a 0th ("zeroth") element, a 1st ("first") element etc.
  * **E.g.,** `list.get(5)` should return list's 5th element.
  * ☠️ Ordered is NOT the same as sorted.

The [**array list**](https://en.wikipedia.org/wiki/Dynamic_array) (aka a _dynamic array_, _stretchy buffer_, or _vector_*) data structure implements the list abstract data type using an array.
  * An array list's **length** is the number of elements stored inside it.
  * An array list stores its elements inside of an array.
  * An array list's **capacity** is the length this internal array.
  * ☠️ An array list's length is NOT the same as its capacity.
    * **E.g.,** imagine an `ArrayList<String>` named `list` currently stores 3 `String`'s in a `String[Array]` of length 8. The array list `list` has length 3 and capacity 8. The array list `list`'s internal array might `[ "Blango", "Sproot", "Sparket", null, null, null, null, null, ]`.


_***Note:** The array list is NOT related to the a mathematical vector, e.g., a Vector2_

## B. Implementing the Data Structure

We will implement an array list that stores Vector2's.

### Write the usage code first.

```java
class CowArrayList<ElementType> {
    int length; // number elements stored in internal array
    int capacity; // total number of slots in internal array
    ElementType[] array;

    @SuppressWarnings("unchecked")
    CowArrayList() {
        this.length = 0;
        this.capacity = 16;
        // NOTE: Java doesn't allow new ElementType[this.capacity]
        //       so we use this workaround
        this.array = (ElementType[]) new Object[this.capacity];
    }
}
```
## C. Using the Data Structure