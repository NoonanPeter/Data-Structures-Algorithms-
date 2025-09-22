package assignment1;

public class DynamicQueue implements Queue<Object> {
    List<Object> Q = new DoubleLinkedList();

    public void enqueue(Object x) {
        // TASK 3.B.a
        Q.append(x); //Uses append function of double linked list to add to queue
    }

    public Object dequeue() {
        // TASK 3.B.b
        if (Q.empty()) { // Check if the Queue is empty
            return null;
        }
        Object item = Q.getFirst(); // Get the data at the front of the queue
        Q.deleteFirst(); // Remove the first node
        return item;
    }

    public Object next() {
        // TASK 3.B.c
        if (empty()){ //Checks if Queue is empty
            return null;
        }
        return Q.getFirst();
    }

    public boolean empty() {
        // TASK 3.B.d
        return Q.empty();
    }

    public static void main(String[] args) {
        Queue<Object> test = new DynamicQueue();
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
