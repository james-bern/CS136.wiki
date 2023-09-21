<img width="256" alt="image" src="https://github.com/james-bern/CS136/assets/5091875/9e459f30-f948-438e-aa19-416de8f4e565">

### I recommend working from 🟢 to 🟦 to ♦️.

```java
import java.util.*;

class Tut02 {
    
    // // Difficulty: ()
    // ({ 5, 4, 7, 0, 0, 7 }, 7) -> 2
    // return -1 if value not found
    static int findFirstIndexOf(int[] array, int value) {
        return -1;
    }
    
    // // Difficulty: []
    // ({ 1, 3, 3, 2, 3, 4 }, 3) -> { 1, 2, 4 }
    static int[] removeAllOccurences(int[] array, int value) {
        return null;
    }
    
    // // Difficulty: <>
    // { { 1, 3 }, { 2, 4, 5, 7 }, { 0, 5 } } -> { 0, 1, 2, 3, 4, 5, 5, 7 }
    // result must still be sorted
    static int[] mergeArrayOfSortedArrays(int[][] arrays) {
        return null;
    }
    
    public static void main(String[] arguments) {
        {
            System.out.print("(): ");
            int[] array = { 5, 4, 7, 0, 0, 7 };
            System.out.println(findFirstIndexOf(array, 7));
        }
        
        {
            System.out.print("[]: ");
            int[] array = { 1, 3, 3, 2, 3, 4 };
            System.out.println(Arrays.toString(removeAllOccurences(array, 3)));
            
        }
        
        {
            System.out.print("<>: ");
            int[][] arrays = { { 1, 3 }, { 2, 4, 5, 7 }, { 0, 5 } }; 
            System.out.println(Arrays.toString(mergeArrayOfSortedArrays(arrays)));
        }
    }
}
```
