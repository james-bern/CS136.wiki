```java
import java.util.*;

class HW01 {
    // returns the length of the hypotenuse of right triangle with legs of lengths a and b
    static double pythagoreanTheorem(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }

    // returns whether n is prime
    static boolean isPrime(int n) {
        if (n < 2) { return false; }
        for (int i = 2; i < n / 2; ++i) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // returns the sum of n's (base-10) digits
    // NOTE: don't use recursion
    static int digitSum(int n) {
        int result = 0;
        while (n > 0) {
            result += n % 10;
            n /= 10;
        }
        return result;
    }

    // returns the sum of hex's (base-16) digits
    // NOTE: Hexadecimal works like this 0, ..., 9, A, ..., F
    //       A is 10, B is 11, ..., F is 15.
    // NOTE: do NOT have separate cases for 'A', 'B', 'C', 'D', 'E', and, 'F'
    //       instead, have only two cases:
    //       - digit (character) in range ['0', '9']
    //       - digit (character) in range ['A', 'F']
    //       - (Optional) any other digit -- print an error and return -1
    // NOTE: should crash using an assert if hex is not a valid hex number
    // NOTE: don't use recursion
    static int hexDigitSum(String hex) {
        int result = 0;
        for (int i = 0; i < hex.length(); ++i) {
            char digit = hex.charAt(i);
            if ('0' <= digit && digit <= '9') {
                result += digit - '0';
            } else if ('A' <= digit && digit <= 'F') {
                result += 10 + (digit - 'A');
            } else {
                assert false;
            }
        }
        return result;
    }

    // returns a String representation of n in the following bigendian notation
    // 0 ->   "0"
    // 1 ->   "1"
    // 2 ->  "10"
    // 3 ->  "11"
    // 4 -> "100"
    // ...
    // NOTE: should crash using an assert if n is negative
    // NOTE: don't use recursion
    // NOTE: sample solution is ~6 lines
    static String getInBinary(int n) {
        assert n >= 0;
        String result = "";
        do {
            result = (n % 2) + result;
            n /= 2;
        } while (n > 0);
        return result;
    }

    public static void main(String[] arguments) {
        Helpers.grade();
    }

    // Runs some basic tests and estimates your grade.
    static void grade() {
        GRADER_BEGIN_PROBLEM("pythagoreanTheorem");
        try { GRADER_ASSERT(Helpers._areApproximatelyEqual(Main.pythagoreanTheorem(3.0, 4.0), 5.0)); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Helpers._areApproximatelyEqual(Main.pythagoreanTheorem(1.0, 1.0), Math.sqrt(2))); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }

        GRADER_BEGIN_PROBLEM("isPrime");
        try { GRADER_ASSERT(Main.isPrime(-3) == false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(0) == false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(1) == false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(2) == true); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(7) == true); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(37) == true); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.isPrime(55) == false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }

        GRADER_BEGIN_PROBLEM("digitSum");
        try { GRADER_ASSERT(Main.digitSum(0) == 0); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.digitSum(22) == 4); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.digitSum(123) == 6); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.digitSum(7770) == 21); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }

        GRADER_BEGIN_PROBLEM("hexDigitSum");
        try { GRADER_ASSERT(Main.hexDigitSum("") == 0); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.hexDigitSum("22") == 4); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.hexDigitSum("F1") == 16); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.hexDigitSum("AB23") == 26); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { try { Main.hexDigitSum("XXX"); GRADER_ASSERT(false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); } } catch (Error error) { _GRADER_HANDLE_ERROR(); }

        GRADER_BEGIN_PROBLEM("getInBinary");
        try { try { Main.getInBinary(-1); GRADER_ASSERT(false); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); } } catch (Error error) { _GRADER_HANDLE_ERROR(); }
        try { GRADER_ASSERT(Main.getInBinary(0).equals(  "0")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(0).equals(  "0")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(1).equals(  "1")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(2).equals( "10")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(3).equals( "11")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(4).equals("100")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }
        try { GRADER_ASSERT(Main.getInBinary(25743).equals("110010010001111")); } catch (Exception exception) { GRADER_HANDLE_EXCEPTION(); }

        GRADER_FINISH_GRADING();
    }

    // Feel free to ignore everything below this comment. //////////////////////

    static boolean _areApproximatelyEqual(double a, double b) {
        return Math.abs(a - b) < 1.0e-5;
    }

    static private boolean graderReset = true;
    static private int graderCurrentProblemIndex;
    static private String gradeCurrentProblemName;
    static private boolean graderProblemCurrentlyPassing;
    static private int gradeNumProblemsPassed;
    static private ArrayList<String> graderPassedProblemNames;
    static private ArrayList<String> graderFailedProblemNames;

    static private void _GRADER_END_PROBLEM() {
        System.out.println();
        if (graderProblemCurrentlyPassing) {
            ++gradeNumProblemsPassed;
            graderPassedProblemNames.add(gradeCurrentProblemName);
        } else {
            graderFailedProblemNames.add(gradeCurrentProblemName);
        }
    }

    static private void GRADER_BEGIN_PROBLEM(String questionName) {
        if (graderReset) {
            graderReset = false;
            graderCurrentProblemIndex = 0;
            graderProblemCurrentlyPassing = false;
            gradeNumProblemsPassed = 0;
            gradeCurrentProblemName = null;
            graderPassedProblemNames = new ArrayList<>();
            graderFailedProblemNames = new ArrayList<>();
            System.out.println("/**");
            System.out.println(" * Helpers.grade()");
            System.out.println(" * + means test passed (function produced correct result OR tripped assert)");
            System.out.println(" * - means test failed (function produced incorrect result OF failed to trip assert)");
            System.out.println(" * x means function crashed (in a way that it wasn't supposed to)");
            System.out.println(" * NOTE: grader assumes you have asserts enabled (using DrJava or passed -ea)");
            System.out.println(" *");
        } else {
            _GRADER_END_PROBLEM();
        }
        gradeCurrentProblemName = questionName;
        ++graderCurrentProblemIndex;
        graderProblemCurrentlyPassing = true;
        System.out.print(" * " + questionName + " ");
    }

    static private void GRADER_ASSERT(boolean shouldBeTrue) {
        System.out.print((shouldBeTrue == true) ? '+' : '-');
        graderProblemCurrentlyPassing &= shouldBeTrue;
    }

    static private void GRADER_HANDLE_EXCEPTION() {
        System.out.print('x');
        graderProblemCurrentlyPassing = false;
    }

    static private void _GRADER_HANDLE_ERROR() {
        System.out.print('+');
    }

    static private void GRADER_FINISH_GRADING() {
        if (graderCurrentProblemIndex != 0) { _GRADER_END_PROBLEM(); }

        int numProblems = graderCurrentProblemIndex;
        int numProblemsIncorrect = numProblems - gradeNumProblemsPassed;

        char grade = 'C'; {
            if (numProblemsIncorrect == 0) {
                grade = 'A';
            } else if (numProblemsIncorrect == 1) {
                grade = 'B';
            } 
        }

        System.out.println(" * ");
        System.out.println(" * Passed all tests " + graderPassedProblemNames);
        System.out.println(" * Failed some test " + graderFailedProblemNames);
        System.out.println(" * ");
        System.out.println(" * Grade ~ " + grade);
        System.out.println(" **/");

        graderReset = true;
    }
}
```