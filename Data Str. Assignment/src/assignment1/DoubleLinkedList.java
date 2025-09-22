package assignment1;

public class DoubleLinkedList implements List<Object> {
    private class ListNode {
        public ListNode(Object x) {
            key = x;
        }
        public Object key;
        public ListNode prev = null;
        public ListNode next = null;
    }
    private ListNode head = null;
    private ListNode tail = null;

    public DoubleLinkedList()
    {
        // TASK 1.A
        head = null; // Sets both head and tail to null
        tail = null;
    }

    public void prepend(Object x) {
        // TASK 1.B
        ListNode n = new ListNode(x);
        if (head == null) { //Sets head and tail to same pointer as list is 1 element
            head = n;
            tail = n;
        } else {
            n.next = head; //Sets next space to prev head element
            head.prev = n; // Points to first element
            head = n; //Sets actual value of first element
        }
    }

    public Object getFirst() {
        // TASK 1.C
        if (head == null) {
            return null; //Skips if list is empty
        }
        return head.key; //Otherwise returns head element
    }

    public void deleteFirst() {
        if (head == null) {
            return; // Do nothing if the list is empty
        }
        head = head.next;
        if (head == null) {  // If the list had only one element
            tail = null;    // Set tail to null as well
        } else {
            head.prev = null;
        }
    }

    public void append(Object x) {
        // TASK 1.E
        ListNode n = new ListNode(x);
        if (tail == null) {
            head = n; //Sets both head and tail to x as there isn't more than 1 element
            tail = n;
        } else {
            n.prev = tail; //Sets the previous node to what tail was
            tail.next = n; //Points tp the new node
            tail = n; //Sets tail to new node
        }
    }

    public Object getLast() {
        // TASK 1.F
        if (tail == null) { //Test is list empty
            System.out.println("List is empty");
        }
        return tail.key; //Otherwise return tail //Key should be on the end
    }

    public void deleteLast() {
        if (tail == null) {
            return; // Do nothing if the list is empty
        }
        if (tail.prev != null) {
            tail = tail.prev; // Move tail to the previous node
            tail.next = null; // Set the new tail's next to null
        } else {
            head = null; // If there's only one element
            tail = null; // Set both head and tail to null
        }
    }

    public boolean empty() {
        // TASK 1.H Determine if the list is empty
        return head == null && tail == null; //Either returns true or false value
    }

    public static void main(String[] args) {
        List<Object> test = new DoubleLinkedList();
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.prepend(i + 100);
        }
        System.out.println(test.empty());
        for (int i=0; i<5; i++) {
            int x = (int)test.getFirst();
            System.out.print(x + " ");
            test.deleteFirst();
        }
        System.out.println();
        for (int i=0; i<10; i++) {
            test.append(i + 200);
        }
        while (!test.empty()) {
            int x = (int)test.getLast();
            System.out.print(x + " ");
            test.deleteLast();
        }
    }
}