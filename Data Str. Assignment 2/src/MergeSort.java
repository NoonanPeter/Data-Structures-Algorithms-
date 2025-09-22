public class MergeSort {

    private static int[] merge(int[] A1, int[] A2) {
        // TASK 2.A.a
        int size = A1.length + A2.length;
        int[] A = new int[size];
        int indexA1 = 0;
        int indexA2 = 0;
        int indexA = 0;

        // Merge elements until all elements in both arrays are processed
        while (indexA1 != A1.length || indexA2 != A2.length) {
            // Compare elements from A1 and A2 and add the smaller one to A
            if (indexA1 < A1.length && (indexA2 >= A2.length || A1[indexA1] < A2[indexA2])) {
                A[indexA] = A1[indexA1];
                indexA1++;
            } else {
                A[indexA] = A2[indexA2];
                indexA2++;
            }
            indexA++;
        }
        return A; // Return the merged array
    }

    public static int[] mergesort(int[] A) {
        // TASK 2.A.b
        int inputlength = A.length;

        // Base case: If the array has one or no elements, it is already sorted
        if (inputlength < 2) {
            return A;
        }

        // Splitting the array into two halves
        int middle = inputlength / 2;
        int[] lefthalf = new int[middle];
        int[] righthalf = new int[inputlength - middle];

        // Copy elements into the left half
        for (int i = 0; i < middle; i++) {
            lefthalf[i] = A[i];
        }

        // Copy elements into the right half
        for (int i = middle; i < inputlength; i++) {
            righthalf[i - middle] = A[i];
        }

        // Recursively sort each half and merge them
        lefthalf = mergesort(lefthalf);
        righthalf = mergesort(righthalf);
        A = merge(lefthalf, righthalf); // Merge the sorted halves

        return A; // Return the sorted array
    }

    private static void print(int[] A) {
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + ((i < A.length - 1) ? ", " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        print(merge(new int[]{1, 3, 5, 7, 9}, new int[]{2, 4, 6, 8}));
        print(mergesort(new int[]{5, 2, 8, 1, 3, 9, 7, 4, 6}));
    }
}
