![image](https://github.com/james-bern/CS136/assets/5091875/1340af26-bc4e-4204-ae87-bfa59c34eb82)

![image](https://github.com/james-bern/CS136/assets/5091875/e8b57910-2c8c-4aec-b60e-ea3dce2d09f8)

# README
## Lexicon
* 

## Overview
* Let's implement some fundamental linked list functions!
    * They're like little puzzles :)
    * Goal: Get you comfortable working with linked lists and get warmed up for trees next week. 🌞🌴

## Coding Tips
### For-each loop
* A **for-each loop** can be a convenient way to iterate through the elements in an array or ArrayList (or Set, ...). For example, we could iterate through a node's children.
    ```java
    for (Node child : curr.children) {
        ...
    }
    ```
### Filtering a for loop with `if (...) { continue; }`
* The `if (...) { continue; }` pattern lets us skip certain iterations of a for (or for-each) loop. For example, we could skip a node's null children (empty slots).
    ```java
    for (Node child : curr.children) {
        if (child == null) { continue; }

        ...
    }
    ```


# Specification
* **To get a A:**
    * ✅ 
        * 🚨
* **To get an S:**


# Submission Instructions
* Put the output of `runAutograder()` in a comment at the top of your code file.

# Starter Code
1. Grab an updated [Cow.java](https://github.com/james-bern/CS136/blob/main/Cow.java).
1. Create a new file called `HW09.java` and copy and paste the starter code below inside.
1. Open both `Cow.java` and `HW09.java` in DrJava
1. Click on `HW09.java`
1. `Compile` and `Run`
## HW09.java
```java
```