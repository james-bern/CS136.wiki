class CowArrayList {
    int length;
    int capacity;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 4;
        this.internalArray = new String[this.capacity];
    }

    void add(String element) {
        if (this.length == this.capacity) { // internal array is full
            this.capacity *= 2;
            String[] newInternalArray = new String[this.capacity];
            for (int i = 0; i < this.length; ++i) {
                newInternalArray[i] = this.internalArray[i];
            }
            this.internalArray = newInternalArray;
        }
        this.internalArray[this.length++] = element;
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);    // 0
        System.out.println(arrayList.capacity);  // 4
        Cow.printArray(arrayList.internalArray); // [ null, null, null, null, ]
        for (int i = 0; i < 9; ++i) {
            arrayList.add(Cow.pokemon[i]);
            Cow.printArray(arrayList.internalArray);
        }
        // [ Bulbasaur, null, null, null, ]
        // [ Bulbasaur, Ivysaur, null, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, null, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, ]
        // [ Bulbasaur, Ivysaur, Venusaur, Charmander, Charmeleon, null, null, null, ]
        // ...
        // [ Bulbasaur, ..., Blastoise, null, ..., null, ]
        System.out.println(arrayList.length);    // 9
        System.out.println(arrayList.capacity);  // 16
    }
}
