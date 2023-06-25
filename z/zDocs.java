/*
```diff
+ class CowArrayList {
+     public static void main(String[] args) {
+ 
+     }
+ }
```
*/


/*
```diff
class CowArrayList {
    public static void main(String[] args) {
+       CowArrayList arrayList = new CowArrayList();
+       System.out.println(arrayList.length); // 0
+       Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
    }
}
```
*/

/*
class CowArrayList {
+     int length;
+     String[] internalArray;
+     CowArrayList() {
+         this.length = 0;
+         this.internalArray = new String[4];
+     }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length); // 0
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
    }
}
*/


class CowArrayList {
    int length;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.internalArray = new String[4];
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length); // 0
-         Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
+         System.out
    }
}


/*
class CowArrayList {
    int length;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.internalArray = new String[4];
    }

    public String toString() {
        String result = "< ";
        for (int i = 0; i < length; ++i) {
            result += this.get(i) + ", ";
        }
        result += ">";
        return result;
    }

    String get(int index) {
        return this.internalArray[index];
    }

    void add(String element) {
        if (this.length == this.internalArray.length) { // internal array is full
            String[] newInternalArray = new String[2 * this.internalArray.length];
            for (int i = 0; i < this.length; ++i) {
                newInternalArray[i] = this.internalArray[i];
            }
            this.internalArray = newInternalArray;
        }
        this.internalArray[this.length++] = element;
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList); // [ null, null, null, null, ]
        System.out.println(arrayList.length);    // 0

        // [ Bulbasaur, null, null, null, ]
        // [ Bulbasaur, Ivysaur, null, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, Charmeleon, null, null, null, ]
        // ...
        // [ Bulbasaur, ..., Blastoise, null, ..., null, ]
        for (int i = 0; i < 9; ++i) {
            arrayList.add(Cow.pokemon[i]);
            System.out.println(arrayList);
        }

        System.out.println(arrayList.length); // 9
    }
}
*/
