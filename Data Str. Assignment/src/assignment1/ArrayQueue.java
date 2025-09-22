package assignment1;

public class ArrayQueue implements Queue<Object> {
    private Object[] Q;
    private int head;
    private int tail;
    private int size;


    public ArrayQueue(int capacity) {
        // TASK 3.A.a
        Q = new Object[capacity]; //Initialise new array setting head, tail and size to 0
        head = 0;
        tail = 0;
        size = 0;
    }

    public void enqueue(Object x) {
        // TASK 3.A.b
        if (size == Q.length) {
            System.out.println("Queue is full"); //Checks if array is full
        }
        Q[tail] = x;
        tail = (tail + 1) % Q.length; //Finds remainder to make sure queue doesn't go over capacity
        size++;
    }

    public Object dequeue() {
        // TASK 3.A.b
        Object x = Q[head];
        head = (head + 1) % Q.length; //Finds remainder to make sure queue doesn't go over size
        size --;
        return x;
    }

    public Object next() {
        // TASK 3.A.d
        if (Q.length == 0) {
            throw new RuntimeException("Queue empty"); //Checks if queue is empty
        }
        return Q[head]; //Returns value of Q at index head
    }

    public boolean empty() {
        // TASK 3.A.e
        return size == 0; //Checks if true or false
    }

    public static void main(String[] args) {
        Queue<Object> test = new ArrayQueue(20);
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.enqueue(i+100);
        }
        System.out.println(test.empty());
        System.out.println(test.next());
        for (int i=0; i<5; i++) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
        for (int i=0; i<15; i++) {
            test.enqueue(i);
        }
        while (!test.empty()) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
    }
}