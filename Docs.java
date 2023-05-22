class CowArrayList {
    int length;
    int capacity;
    String[] internalArray;
    CowArrayList() {
        this.length = 0;
        this.capacity = 8;
        this.internalArray = new String[this.capacity];
    }

    public static void main(String[] args) {
        CowArrayList arrayList = new CowArrayList();
        System.out.println(arrayList.length);        // 0
        System.out.println(arrayList.capacity);      // 8
        Cow.printArray(arrayList.internalArray);     // [ null, null, null, null, null, null, null, null ]
        for (int i = 0; i < 9; ++i) {
            arrayList.add(Cow.pokemon[i]);
            Cow.printArray(arrayList.internalArray);
        }
    }
}
