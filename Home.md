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

```java
int[] array = { 3, 3, 9, 81 };
Cow.print(array);
```

```java
int[] array = new int[8];
for (int i = 0; i < array.length; ++i) {
    array[i] = i;
}
Cow.print(array);
```

```java
int[] array = { 1, 2, 3, 4, 5 };

System.out.print("before being reversed: ");
Cow.print(array);

for (int i = 0; i < array.length / 2; ++i) {
    int j = (array.length - 1) - i;
    int tmp = array[i];
    array[i] = array[j];
    array[j] = tmp;
}

System.out.print(" after being reversed: ");
Cow.print(array);
```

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