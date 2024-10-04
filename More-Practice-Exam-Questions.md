These are longer standalone questions, representative of the harder standalone on my exams.

1. What does this code print?
    ```java
    int[] array = { 2, 3, 4 };
    
    ArrayList<Integer> list = new ArrayList<>();
    for (int i = 0; i < array.length; ++i) {
        for (int repetition = 0; repetition < 3; ++repetition) {
              list.add(array[i]);
        }
    }
    PRINT(list);
    
    for (int i = 0; i < list.size() / 2; ++i) {
         int j = (list.size() - 1) - i;
         int tmp = list.get(i);
         list.set(i, list.get(j));
         list.set(j, tmp);
    }
    
    PRINT(list);
    
    for (int i = 0; i < list.size(); ++i) {
         list.set(i, list.get(list.get(i))); // <- Read this carefully!
    }
    
    PRINT(list);
    ```

1. Implement this function:
    ```java
    // Returns the difference between the largest and smallest numbers in the array.
    // NOTE: Returns 0.0 if array has length 1
    // NOTE: Crashes if array is null or has length 0
    //
    // EXAMPLE: findRange({ 1.0, 5.0, -10.0 }) -> 15.0
    // EXAMPLE: findRange({ 1.0, 1.0, 1.0 }) -> 0.0
    double findRange(double[] array) {
        ...
    }
    ```

1. Implement this function.
    ```java
    // Does an update of Pascal's triangle:
    // NOTE: Don't modify the input array, return a new array.
    //
    // EXAMPLE: { 1 }          -> { 1, 1 }
    // EXAMPLE: { 1, 1 }       -> { 1, 2, 1 }
    // EXAMPLE: { 1, 2, 1 }    -> { 1, 3, 3, 1 }
    // EXAMPLE: { 1, 3, 3, 1 } -> { 1, 4, 6, 4, 1 }
    int[] pascalIteration(int[] array) {
        ...
    }
    ```


