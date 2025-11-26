package dsa14;
class LinkedListDemo {
    Node head;

    // Append node at the end
    public void append(int data) {
        Node newNode = new Node(data);

        // If list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;  // Traverse to last node
        }

        temp.next = newNode;  // Attach at the end
    }

    // Print list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
    }
}
public class Main2 {
    public static void main(String[] args) {

        LinkedListDemo list = new LinkedListDemo();

        // Step 1: Node with 56
        list.append(56);

        // Step 2: Append 30
        list.append(30);

        // Step 3: Append 70
        list.append(70);

        // Output: 56 -> 30 -> 70
        list.printList();
    }
}


