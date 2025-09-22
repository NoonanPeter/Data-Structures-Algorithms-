public class DivideAndConquer {
    static int count = 1; // Counter for the Tower of Hanoi moves

    public static int fibonacci(int n) {
        // TASK 1.A.a
        if (n <= 1) {
            return n; // Base cases: Fibonacci(0) = 0, Fibonacci(1) = 1
        } else {
            // Recursive case: Fibonacci(n) = Fibonacci(n-1) + Fibonacci(n-2)
            return (fibonacci(n - 1) + fibonacci(n - 2));
        }
    }

    public static int search(int[] A, int v) {
        int inputlength = A.length; // Length of the input array
        int left = 0;               // Left boundary of the search
        int right = inputlength - 1; // Right boundary of the search

        // Repeat while the search range is valid
        while (left <= right) {
            // Calculate the middle index to avoid overflow
            int middle = left + (right - left) / 2;

            // Check if the middle element is the target=
            if (A[middle] == v) {
                return middle; // Target found
            }

            // Narrow down the search range
            if (v < A[middle]) {
                right = middle - 1; // Search the left half
            } else {
                left = middle + 1; // Search the right half
            }
        }

        return -1; // Target not found
    }

    public static void hanoi(int n, char A, char B, char C) {
        // TASK 1.A.c
        if (n == 1) {
            // Base case: Move a single disk directly from A to C
            System.out.println(count + " Move " + A + " to " + C); // Print the move
        } else {
            //Move the top n-1 disks from A to B using C as auxiliary
            hanoi(n - 1, A, C, B);

            //Move the nth disk from A to C
            System.out.println(count + " Move " + A + " to " + C); // Print the move
            count++; // Increment the move counter

            //Move the n-1 disks from B to C using A as auxiliary
            hanoi(n - 1, B, A, C);
        }
    }

    // Main function to demonstrate divide and conquer algorithms
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println(fibonacci(i));
        }
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.println(search(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, i));
        }
        System.out.println();
        hanoi(4, 'A', 'B', 'C');
    }
}
