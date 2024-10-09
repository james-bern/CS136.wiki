* Implement a stack using an array list.
* Implement a queue using an array list.
* Fill in the `?` for the big O runtime in the comments.

```java
import java.util.ArrayList;
class Tut05 extends Cow {

	static class XStack {

		ArrayList<String> list;

		XStack() {
			list = new ArrayList<>();
		}

		// This function is called by PRINT(...)
		// NOTE: Make sure to indicate top and bottom of stack
		public String toString() {
			// TODO: Choose between options (a) and (b)
			//       for how you will store your stack
			// (a) return "BOTTOM" + list.toString() + "TOP";
			// (b) return "TOP" + list.toString() + "BOTTOM";
		}


		// Worst-Case Runtime: O(?)
		int size() {
			return list.size();
		}

		// Worst-Case Runtime: O(?)
		void push(String element) {
			// TODO
		}

		// Worst-Case Runtime: O(?)
		String pop() {
			// TODO
			return null;
		}

		// Worst-Case Runtime: O(?)
		String peek() {
			// TODO
			return null;
		}

	}


	static class XQueue {

		ArrayList<String> list;

		XQueue() {
			list = new ArrayList<>();
		}

		// This function is called by PRINT(...)
		// NOTE: Make sure to indicate back and front of queue
		public String toString() {
			return "TODO (XQueue): Implement toString()";
		}


		// Worst-Case Runtime: O(?)
		int size() {
			return list.size();
		}

		// Worst-Case Runtime: O(?)
		void add(String element) {
			// TODO
		}

		// Worst-Case Runtime: O(?)
		String remove() {
			// TODO
			return null;
		}

		// Worst-Case Runtime: O(?)
		String peek() {
			// TODO
			return null;
		}

	}


	public static void main(String[] arguments) {
		XStack stack = new XStack();
		stack.push("Hello");
		stack.push("Cruel");
		stack.push("World");
		PRINT(stack.peek()); // World
		PRINT(stack.size()); // 3
		PRINT(stack);        // ???
		PRINT(stack.pop());  // World
		PRINT(stack.pop());  // Cruel
		PRINT(stack.pop());  // Hello

		PRINT();
		PRINT();

		XQueue queue = new XQueue();
		queue.add("Hello");
		queue.add("Cruel");
		queue.add("World");
		PRINT(queue.peek());   // Hello
		PRINT(queue.size());   // 3
		PRINT(queue);          // ???
		PRINT(queue.remove()); // Hello
		PRINT(queue.remove()); // Cruel
		PRINT(queue.remove()); // World
	}

} 
```