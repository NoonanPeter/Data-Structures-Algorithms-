public class QuickSort {

    private static int partition(int[] A, int p, int r) {
        // TASK 2.B.a
        int x = A[r];
        int i = p - 1;

        // Loop through elements from p to r-1
        for (int j = p; j < r; j++) {
            // If the current element is smaller than or equal to the pivot
            if (A[j] <= x) {
                i++; // Increment the pointer for the smaller region

                // Swap A[i] and A[j] to place the smaller element in the correct position
                int temp = A[i];
                A[i] = A[j];
                A[j] = temp;
            }
        }

        // Place the pivot element in its correct position
        int temp = A[i + 1];
        A[i + 1] = A[r];
        A[r] = temp;

        return i + 1; // Return the pivot index
    }

    private static void quicksort(int[] A, int p, int r) {
        // TASK 2.B.b
        if (p < r) {
            // Partition the array and get the pivot index
            int q = partition(A, p, r);

            // Recursively sort the left subarray
            quicksort(A, p, q - 1);

            // Recursively sort the right subarray
            quicksort(A, q + 1, r);
        }
    }

    public static void quicksort(int[] A) {
        quicksort(A, 0, A.length - 1); // Sort the entire array
    }

    private static void print(int[] A) {
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + ((i < A.length - 1) ? ", " : ""));
        }
        System.out.println();
    }


    public static void main(String[] args) {
        int[] A = new int[]{5, 2, 8, 1, 3, 9, 7, 4, 6};
        quicksort(A);
        print(A);
    }
}
