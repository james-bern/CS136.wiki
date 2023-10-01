```java
import java.util.*;

class HW02A {
    static void simulate1DAutomaton(int rule) {
        assert (rule >= 0) && (rule < 256);

        int[] ruleInBinaryReadingRightToLeft = new int[8]; {
            int tmpRule = rule;
            for (int i = 0; i < 8; ++i) {
                ruleInBinaryReadingRightToLeft[i] = tmpRule % 2;
                tmpRule /= 2;
            }
        }
        
        int[] curr = new int[79];
        int[] next = new int[curr.length];
        curr[curr.length / 2] = 1;
        
        for (int generation = 0; generation < 32; ++generation) {
            {
                String string = "";
                for (int i = 0; i < curr.length; ++i) {
                    if (curr[i] == 0) {
                        string += ' ';
                    } else {
                        string += 'X';
                    }
                }
                System.out.println(string);
            }
            
            {
                for (int i = 1; i < curr.length - 1; ++i) {
                    int neighborhoodInDecimal = 4 * curr[i - 1] + 2 * curr[i] + curr[i + 1];
                    next[i] = ruleInBinaryReadingRightToLeft[neighborhoodInDecimal];
                }
                
                for (int i = 0; i < curr.length; ++i) {
                    curr[i] = next[i];
                }
            }
            
        }
    }
    
    public static void main(String[] arguments) {
        simulate1DAutomaton(22);
        
        for (int rule = 0; rule < 5; ++rule) {
            System.out.println("\n----------------------------------- RULE " + rule + " -----------------------------------\n");
            simulate1DAutomaton(rule);
        }
    }
}    
```