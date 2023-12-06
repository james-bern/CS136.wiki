```java
    // Get whether the arrays A and B have all the exact same elements
    // in the exact same order.
    // 
    // Worst-case Time: O(n)
    // Worst-case Space: O(1)
    static boolean areEqual(int[] A, int[] B) {
        if (A.length != B.length) return false;
        for (int i = 0; i < A.length; ++i) {
            if (A[i] != B[i]) return false;
        }
        return true;
    }

    // Get whether the array is sorted.
    // The empty array is considered to be sorted.
    // NOTE: For us, sorted means "in ascending order."
    // 
    // Worst-case Time: O(n)
    // Worst-case Space: O(1)
    static boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; ++i) {
            int j = i + 1;
            if (array[i] > array[j]) return false;
        }
        return true;
    }

    // Get the index of the first element in array with this value.
    // Returns -1 if no such element exists.
    // 
    // Worst-case Time: O(n)
    // Worst-case Space: O(1)
    static int linearSearch(int[] array, int value) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    // Get the index of the first element in array with this value.
    // Returns -1 if no such element exists.
    // NOTE!: array must be sorted; otherwise returns nonsense.
    // 
    // Worst-case Time: O(log n)
    // Worst-case Space: O(1)
    static int binarySearch(int[] array, int value) {
        if (array.length == 0) return -1;
        int i = 0;
        int j = array.length - 1;
        int k = -1;
        do {
            k = (i + j) / 2;
            if (value == array[k]) {
                return k;
            } else if (value < array[k]) {
                j = k - 1;
            } else {
                i = k + 1;
            }
        } while (i <= j);
        return -1;
    }


    // Sorts the array in-place using bubble sort.
    // NOTE: Best-case runtime is better than worst-case runtime.
    // 
    // Worst-case Time: O(n^2)
    // Best-case Time: O(n)
    // Worst-case Space: O(1)
    static void bubbleSort(int[] array) {
        // HINT: Look up bubble sort on Wikipedia.
        for (int rep = 0; rep < array.length; ++rep) {
            boolean madeAnySwaps = false;
            for (int i = 0; i < (array.length - 1) - rep; ++i) {
                if (array[i] > array[i + 1]) {
                    madeAnySwaps = true;
                    int tmp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = tmp;
                }
            }
            if (!madeAnySwaps) break;
        }
    }


    static class Node {
        int value;
        Node rightChild;
        Node leftChild;
        Node(int value) {
            this.value = value;
            this.rightChild = null;
            this.leftChild = null;
        }
    }

    static class BinarySearchTree {
        Node root;
        void add(int value) {
            Node newNode = new Node(value);
            if (root == null) {
                root = newNode;
                return;
            }
            Node curr = root;
            while (true) {
                if (value < curr.value) {
                    if (curr.leftChild == null) {
                        curr.leftChild = newNode;
                        return;
                    } else {
                        curr = curr.leftChild;
                    }
                } else {
                    if (curr.rightChild == null) {
                        curr.rightChild = newNode;
                        return;
                    } else {
                        curr = curr.rightChild;
                    }
                }
            }
        }
        ArrayList<Integer> gatherNodesIntoSortedArrayList() {
            ArrayList<Integer> result = new ArrayList<>();
            _gatherHelper(root, result);
            return result;
        }
        void _gatherHelper(Node curr, ArrayList<Integer> result) {
            if (curr.leftChild != null) _gatherHelper(curr.leftChild, result);
            result.add(curr.value);
            if (curr.rightChild != null) _gatherHelper(curr.rightChild, result);
        }
    }

    // Sort the array using (out-of-place) tree sort.
    //
    // 1) Build a BinarySearchTree object out of the array.
    //
    //    No work-arounds allowed.
    //    You MUST implement an add function, and use it like this:
    //
    //    for (int element : array) {
    //        binarySearchTree.add(element);
    //    }
    //
    // 2) Traverse the binary search tree
    //    (using the appropriate traversal order)
    //    to gather the elements in sorted order.
    //
    // NOTE: You can (and should) write more functions.
    // NOTE: You must document all functions.
    // 
    // Worst-case Time: O(n^2) // our tree is NOT self-balancing!
    // Worst-case Space: O(n)
    static void treeSort(int[] array) {
        BinarySearchTree binarySearchTree = new BinarySearchTree();
        for (int element : array) {
            binarySearchTree.add(element);
            printBinaryTree(binarySearchTree.root);
        }

        // HINT: Here is a function I wrote that can print your tree (or heap)
        //       Definitely print the tree to check your work!
        //       Try lots of different test cases!
        // printBinaryTree(binarySearchTree.root);

        // v This is meh, but fine :)
        ArrayList<Integer> tmp = binarySearchTree.gatherNodesIntoSortedArrayList();
        assert(array.length == tmp.size());
        for (int i = 0; i < array.length; ++i) array[i] = tmp.get(i);
    }
```