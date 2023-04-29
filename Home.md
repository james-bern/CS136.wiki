# 🐄 Cow.java
## 🅰️ array
```java
int length;
```

* To initialize an array, you can use, e.g., ```int[] array = new int[16];```, which creates an array of 16 ints.
* You can also use, e.g., ```int[] array = { 42, -1, 64 };```, which creates and initializes an array at the same time.
* ```array[i] = foo;``` sets the i-th element of array (to foo)
* ```foo = array[i];``` gets the i-th element of array (and assigns it to foo)

```c
// Creates an array with entries { 0, 1, 2, 3, 4, 5, 6, 7 }.
int[] array = new int[8];
for (int i = 0; i < array.length; ++i) {
    array[i] = i;
}
```

```c
// Creates an array and prints the entries of an array.
int[] array = { 3, 3, 9, 81 };
for (int i = 0; i < array.length; ++i) {
    System.out.println(array[i]);
}
```

## 🧵 String
```java
int length();
char charAt(int index);
String substring(int beginIndexInclusive, int endIndexExclusive);
```

## 💪 Vector (stretchy buffer, dynamic array)

## 🗺 HashMap (hash table)