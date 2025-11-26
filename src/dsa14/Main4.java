package dsa14;

class LinkedListDemo5 {
    Node head;

    // Append nodes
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

    // Delete first element (pop)
    public int pop() {
        if (head == null) {
            throw new RuntimeException("List is empty, nothing to pop");
        }

        int poppedValue = head.data;  
        head = head.next;             // New head becomes 30
        return poppedValue;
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
public class Main4 {
    public static void main(String[] args) {

        LinkedListDemo5 list = new LinkedListDemo5();

        // Initial list: 56 -> 30 -> 70
        list.append(56);
        list.append(30);
        list.append(70);

        // Delete first element
        int deleted = list.pop();
        System.out.println("Deleted: " + deleted);

        // Final list: 30 -> 70
        list.printList();
    }
}

