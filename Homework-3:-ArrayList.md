# Homework 3: ArrayList

## Reading

### list

* The [**list**](https://en.wikipedia.org/wiki/List_(abstract_data_type)) (_aka_ sequence) abstract data type is an ordered collection of elements.
  * The word **ordered** means that a list has a 0th ("zeroth") element, a 1st ("first") element etc.
    * _E.g.,_ imagine a `List<String> list;` that stores the sequence of elements `"How", "Now", "Brown", "Cow"`. Calling `list.get(2)` should return `"Brown"`, which is `list`'s 2nd element.
    * ☠️ Ordered does NOT the same thing as sorted.

### array list

* The [**array list**](https://en.wikipedia.org/wiki/Dynamic_array) (_aka_ a dynamic array, stretchy buffer, or **vector**) data structure implements the list abstract data type using an array.
  * An array list's **length** is the number of elements stored inside it.
  * An array list stores its elements inside of an array.
  * An array list's **capacity** is the length this internal array.
  * ☠️ An array list's length is NOT the same as its capacity.
    * _E.g.,_ imagine an `ArrayList<String> list;` that is currently storing 3 `String`'s in a `String[Array]` of length 8. This array list has length 3 and capacity 8. Its internal array might be `[ "Blango", "Sproot", "Sparket", null, null, null, null, null, ]`.
  * ☠️ Even though "vector" is another name for an array list, it is NOT related to the [vector from math and physics](https://en.wikipedia.org/wiki/Vector_(mathematics_and_physics)).

## Implementing the Data Structure

Let's implement an array list!
For now, let's not worry about making it "generic," i.e. able to store any type.
To start, we'll assume it stores `Vector2`'s.
Once we are confident the `Vector2` version works perfectly, I'll show you how to go back and make it generic. 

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
## Using the Data Structure