package dsa14;

class LinkedListDemo1 {
    Node head;

    // Append node at the end
    public void append(int data) {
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

    // Insert a new node after a given key
    public void insertAfter(int key, int data) {
        Node temp = head;

        // Search for the key
        while (temp != null && temp.data != key) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Key not found!");
            return;
        }

        Node newNode = new Node(data);
        newNode.next = temp.next;  // Point to next node (70)
        temp.next = newNode;       // Link new node after 56
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
    }
}

public class Main3 {
    public static void main(String[] args) {

        LinkedListDemo1 list = new LinkedListDemo1();

        list.append(56);   // First Node
        list.append(70);   // Second Node

        // Insert 30 between 56 and 70
        list.insertAfter(56, 30);

        list.printList();   // Output: 56 -> 30 -> 70
    }
}
