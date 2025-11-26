package dsa14;
class LinkedListDemo6 {
    Node head;

    // Append node at end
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

    // Delete last node (popLast)
    public int popLast() {
        if (head == null) {
            throw new RuntimeException("List is empty, nothing to delete");
        }

        // Only one node
        if (head.next == null) {
            int val = head.data;
            head = null;
            return val;
        }

        // Traverse to second-last node
        Node temp = head;
        while (temp.next.next != null) {  
            temp = temp.next;
        }

        int val = temp.next.data;  // Last node's value
        temp.next = null;          // Remove last node
        return val;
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

public class Main5 {

	public static void main(String[] args) {
		  LinkedListDemo6 list = new LinkedListDemo6();

	        // Initial sequence: 56 -> 30 -> 70
	        list.append(56);
	        list.append(30);
	        list.append(70);

	        int deleted = list.popLast();
	        System.out.println("Deleted last: " + deleted);

	        // Final output: 56 -> 30
	        list.printList();

	}

}
