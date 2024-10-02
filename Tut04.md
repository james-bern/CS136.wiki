**NOTE:** If you finish early, implement `remove(int index)` and add more test code 🙂👍 You can also implement `bubbleSort()` and `quickSort()`.

```java
import java.util.Arrays;
class Tut04 extends Cow { 

	static class XArrayList {
		int length;
		String[] internalArray;

		// Constructor
		XArrayList() {
			this.length = 0;
			this.internalArray = new String[2];
		}

		void add(String element) {
			// TODO
		}

		void add(int index, String element) {
			// TODO
		}

		// This function is called when we print.
		public String toString() {
			String result = "";
			result += "[";
			for (int i = 0; i < this.length; ++i) {
				result += this.internalArray[i];
				if (i != (this.length - 1)) result += ", ";
			}
			result += "]";
			result += " // ";
			result += Arrays.toString(this.internalArray);
			return result;
		}
	}

	public static void main(String[] arguments) {
		XArrayList list = new XArrayList();
		PRINT(list); // [] // [null, null]

		list.add("Hello");
		PRINT(list); // [Hello] // [Hello, null]

		list.add("Cruel");
		PRINT(list); // [Hello, Cruel] // [Hello, Cruel]

		list.add("World");
		PRINT(list); // [Hello, Cruel, World] // [Hello, Cruel, World, null]

		list.add(1, "Mister");
		PRINT(list); // [Hello, Mister, Cruel, World] // [Hello, Mister, Cruel, World]

		list.add(0, "Oh");
		PRINT(list); // [Oh, Hello, Mister, Cruel, World] // [Oh, Hello, Mister, Cruel, World, null, null, null]
	}
}
```