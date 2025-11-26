package dsa14;

class LinkedList1 {

    Node head;

    // Add node at the end
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Print linked list
    public void printList() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public static void main(String[] args) {

        LinkedList1 list = new LinkedList1();

        list.add(56);
        list.add(30);
        list.add(70);

        list.printList();   // Output: 56 30 70
    }
}
