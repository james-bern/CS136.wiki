# ☕ Cow.java
## 👩‍🔬 math
* inclusive
* exclusive

## 🐄 Cow
```java
Cow.print(array);
```

## 🅰️ array
```java
class E[] {
    int length;
}
```

* ```int[] array = new int[16];``` creates a new array (of 16 ints).
* ```int[] array = { 42, -1, 64 };``` creates and initializes an array (of three ints to ```{ 42, -1, 64 }```).
* ```array[i] = foo;``` sets the i-th element of an array (to foo)
* ```foo = array[i];``` gets the i-th element of an array (and assigns it to foo)

<details><summary>sample code</summary>
```java
// Creates and initializes an array to { 3, 3, 9, 81 } and prints its entries.
int[] array = { 3, 3, 9, 81 };
for (int i = 0; i < array.length; ++i) {
    System.out.println(array[i]);
}
```

```java
// Creates an array and sets its entries to { 0, 1, 2, 3, 4, 5, 6, 7 }.
int[] array = new int[8];
for (int i = 0; i < array.length; ++i) {
    array[i] = i;
}
```

```java
// Creates an array and reverses its entries.
int[] array = { 0, 1, 2, 3, 4 };
for (int i = 0; i < array.length / 2; ++i) {
    int j = (array.length - 1) - i;
    int tmp = array[i];
    array[i] = array[j]
    array[j] = tmp;
}
```
</details>

## 🧵 String
```java
class String {
    int length();
    char charAt(int index);
    String substring(int beginIndexInclusive, int endIndexExclusive);
}
```

## 💪 Vector (stretchy buffer, dynamic array)

## 🗺 HashMap (hash table)