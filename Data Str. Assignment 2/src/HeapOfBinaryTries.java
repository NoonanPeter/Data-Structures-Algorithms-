public class HeapOfBinaryTries {
    private BinaryTrie[] A;
    private int heapsize;


    private void heapify(int i) {
        while (true) {
            int smallest = i;          // Start with the current node as the smallest
            int left = 2 * i + 1;      // Index of the left child
            int right = 2 * i + 2;     // Index of the right child

            // Check if the left child exists and is smaller than the current node
            if (left < heapsize && A[left].compare(A[smallest])) {
                smallest = left;
            }

            // Check if the right child exists and is smaller than the current smallest
            if (right < heapsize && A[right].compare(A[smallest])) {
                smallest = right;
            }

            // If the current node is not the smallest, swap it with the smallest and continue
            if (smallest != i) {
                BinaryTrie temp = A[i];
                A[i] = A[smallest];
                A[smallest] = temp;
                i = smallest; // Move down to the smallest child
            } else {
                break; // Stop when the heap property is satisfied
            }
        }
    }

    public HeapOfBinaryTries(BinaryTrie[] A) {
        this.A = A;            // Initialize the heap array
        this.heapsize = A.length; // Set the heap size

        // Build the heap by heapifying all non-leaf nodes from the bottom up
        for (int i = (heapsize / 2) - 1; i >= 0; i--) {
            heapify(i);
        }
    }

    public BinaryTrie extractMin() {
        if (heapsize == 0) {
            throw new RuntimeException("Heap underflow"); // Error if the heap is empty
        }

        BinaryTrie min = A[0]; // Store the smallest element
        A[0] = A[heapsize - 1]; // Replace the root with the last element
        heapsize--;            // Reduce the heap size
        heapify(0);            // Restore the heap property

        return min;            // Return the smallest element
    }

    public void insert(BinaryTrie x) {
        if (heapsize == A.length) {
            throw new RuntimeException("Heap overflow"); // Error if the heap is full
        }

        int i = heapsize; // Insert at the next available position
        heapsize++;       // Increase the heap size

        // Move the new element up the heap until the heap property is restored
        while (i > 0 && x.compare(A[(i - 1) / 2])) {
            A[i] = A[(i - 1) / 2];
            i = (i - 1) / 2; // Move to the parent node
        }
        A[i] = x; // Place the element in its correct position
    }

    // Returns the current size of the heap
    public int size() {
        return heapsize;
    }
}
