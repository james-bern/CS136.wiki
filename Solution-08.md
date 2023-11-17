```java
import java.util.*;

class HW08 {
    static class Node {
        String value; // the actual data stored on the node
        Node next; // a reference (link) to the next node in the list (chain)

        Node(String value) {
            this.value = value;
            this.next = null;
        }

        public String toString() {
            return value;
        }
    }

    static class LinkedList {
        // The head of the list.
        // head being null means the list is empty.
        Node head;

        // Get the value of the node with this index.
        String get(int index) {
            int currIndex = 0;
            Node curr = head;
            while (curr != null) {
                if (currIndex++ == index) {
                    return curr.value;
                }
                curr = curr.next;
            }
            assert false;
            return null;
        }

        // Add a node with the given value to the end of the list.
        // If head is null, the new node becomes the head.
        void add(String value) {
            if (head == null) {
                head = new Node(value);
                return;
            }

            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = new Node(value);
        }

        // Remove the first node in the list that has the given value.
        // NOTE: Make sure you use stringA.equals(stringB) to compare String's.
        //       for example, curr.value.equals(target)
        void remove(String value) {
            Node prev = null;
            Node curr = head;
            while (curr != null) {
                if (curr.value.equals(value)) {
                    if (prev == null) {
                        head = curr.next;
                    } else {
                        prev.next = curr.next;
                    }
                    break;
                }
                prev = curr;
                curr = curr.next;
            }
        }

        // Insert a node with the given value ito the list so that it has the given index.
        void add(int index, String value) {
            Node newNode = new Node(value);

            if (head == null) { assert index == 0; }

            if (index == 0) {
                newNode.next = head;
                head = newNode;
                return;
            }

            int currIndex = 0;
            Node prev = null;
            Node curr = head;
            do {
                if (currIndex++ == index) {
                    prev.next = newNode;
                    newNode.next = curr;
                    return;
                }
                prev = curr;
                curr = curr.next;
            } while (prev != null);

            assert false;
        }

        // Reverse the list in place.
        // The old tail becomes the new head.
        // A list with 0 or 1 elements is not changed.
        // HINT: Consider prev, curr, and next
        void reverse() {
            if (head == null) return;
            Node prev = null;
            Node curr = head;
            while (curr != null) {
                Node tmpNext = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmpNext;
            }
            head = prev;
        }

        boolean isCircular() {
            Node curr = head;
            while (curr != null) {
                curr = curr.next;
                if (curr == head) return true;
            }
            return false;
        }

        ////////////////////////////////////////////////////////////////////////
        ////////////////////////////////////////////////////////////////////////
        ////////////////////////////////////////////////////////////////////////

        // Construct a list from a String of the form "Abe -> Ben -> Cam".
        // For this example input, constructor is equivalent to:
        //    head = new Token("Abe");
        //    head.next = new Token("Ben");
        //    head.next.next = new Token("Cam");
        LinkedList(String _string) {
            String[] array = _tokenize(_string);
            head = null;
            if (array.length > 0) {
                head = new Node(array[0]);
                Node curr = head;
                for (int i = 1; i < array.length; ++i) {
                    curr.next = new Node(array[i]);
                    curr = curr.next;
                }
            }
        }

        // Get the list as a String of the form "Abe -> Ben -> Cam".
        public String toString() {
            if (head == null) return "null";
            String result = head.toString();
            Node curr = head;
            while (curr.next != null) {
                result += " -> ";
                result += curr.next;
                curr = curr.next;
            }
            return result;
        }

        // Compare the list to a String of the form "Abe -> Ben -> Cam".
        void _grade(String _string) {
            String[] array = _tokenize(_string);
            boolean isCorrect;
            if (array == null) {
                isCorrect = (head == null);
            } else {
                isCorrect = true;
                int currIndex = 0;
                Node prev = null;
                Node curr = head;
                while (curr != null) {
                    if (currIndex >= array.length) break;
                    isCorrect &= (array[currIndex++].equals(curr.value));
                    curr = curr.next;
                }
                isCorrect &= (currIndex == array.length);
            }
            _gradeHelper(isCorrect, this.toString(), _string);
        }

        static void _grade(boolean studentAnswer, boolean correctAnswer) {
            _gradeHelper(studentAnswer == correctAnswer, "" + studentAnswer, "" + correctAnswer);
        }
        static void _grade(String studentAnswer, String correctAnswer) {
            _gradeHelper(correctAnswer.equals(studentAnswer), studentAnswer, correctAnswer);
        }

        static void _gradeHelper(boolean isCorrect, String studentAnswer, String correctAnswer) {
            System.out.print(isCorrect ? "[+] " : "[-] ");
            System.out.print(studentAnswer);
            if (!isCorrect) System.err.print(" (EXPECTED: " + correctAnswer + ")");
            System.out.println();
        }

        static String[] _tokenize(String _string) {
            if (_string == null) return null;
            String[] result = _string.split("->");
            for (int i = 0; i < result.length; ++i) result[i] = result[i].trim();
            return result;
        }
    }


    public static void main(String[] arguments) {
        // NOTE: Feel free to write your own little tests in main!
        //       Just make sure you pass the autograder before you submit.

        // LinkedList list = new LinkedList("Abe -> Ben");
        // System.out.println(list);

        grade();
    }

    // Run a full grading script.
    static void grade() {
        System.out.println("\n-- RUNNING AUTOGRADER --\n");

        LinkedList list = new LinkedList("Abe -> Ben");

        LinkedList._grade(list.get(0), "Abe");
        LinkedList._grade(list.get(1), "Ben");

        System.out.println();

        /**/                list._grade("Abe -> Ben");
        list.add("Cam");    list._grade("Abe -> Ben -> Cam");
        list.add("Dan");    list._grade("Abe -> Ben -> Cam -> Dan");
        list.remove("Cam"); list._grade("Abe -> Ben -> Dan");
        list.remove("Dan"); list._grade("Abe -> Ben");
        list.remove("Abe"); list._grade("Ben");
        list.remove("Ben"); list._grade(null);

        System.out.println();

        list = new LinkedList("Gus -> Ivy");
        /**/                list._grade("Gus -> Ivy");
        list.add(1, "Hal"); list._grade("Gus -> Hal -> Ivy");
        list.add(3, "Jax"); list._grade("Gus -> Hal -> Ivy -> Jax");
        list.add(0, "Fid"); list._grade("Fid -> Gus -> Hal -> Ivy -> Jax");
        list.reverse();     list._grade("Jax -> Ivy -> Hal -> Gus -> Fid");

        System.out.println();

        list.head = null;
        /**/                list._grade(null);
        list.reverse();     list._grade(null); // Reversing an empty list does nothing.
        list.add("Zeb");    list._grade("Zeb");

        System.out.println();

        list = new LinkedList("Abe");               LinkedList._grade(list.isCircular(), false);
        list = new LinkedList("Abe -> Ben -> Cam"); LinkedList._grade(list.isCircular(), false);
        list.head.next.next.next = list.head;       LinkedList._grade(list.isCircular(), true);

        // System.out.println(list);
    }
}

```