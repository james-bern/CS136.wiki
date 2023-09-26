# Problems

**I recommend working in order from 🟢 to 🟦 to ♦️.**

```java
import java.util.*;

class Tut02 {
    // // Difficulty: ()
    // ({ 5, 4, 7, 0, 0, 7 }, 7) -> 2
    // return -1 if value not found
    static int findIndexOfFirstOccurrence(int[] array, int value) {
        return -1;
    }
    
    // // Difficulty: []
    // ({ 1, 3, 3, 2, 3, 4 }, 3) -> { 1, 2, 4 }
    static int[] removeAllOccurrences(int[] array, int value) {
        return null;
    }
    
    // // Difficulty: <>
    // { { 1, 3 }, { 2, 4, 5, 7 }, { 0, 5 } } -> { 0, 1, 2, 3, 4, 5, 5, 7 }
    // result must still be sorted
    // you shouldn't have to call a sorting function
    static int[] mergeArrayOfSortedArrays(int[][] arrays) {
        return null;
    }
    
    public static void main(String[] arguments) {
        {
            System.out.print("(): ");
            int[] array = { 5, 4, 7, 0, 0, 7 };
            System.out.println(findIndexOfFirstOccurrence(array, 7));
        }
        
        {
            System.out.print("[]: ");
            int[] array = { 1, 3, 3, 2, 3, 4 };
            System.out.println(Arrays.toString(removeAllOccurrences(array, 3)));
            
        }
        
        {
            System.out.print("<>: ");
            int[][] arrays = { { 1, 3 }, { 2, 4, 5, 7 }, { 0, 5 } }; 
            System.out.println(Arrays.toString(mergeArrayOfSortedArrays(arrays)));
        }
    }
}
```

# Solutions
