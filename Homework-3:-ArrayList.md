# Homework 3: ArrayList

## A. Reading

An _array list_ (also known as a _dynamic array_, _stretchy buffer_, or _vector_*)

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