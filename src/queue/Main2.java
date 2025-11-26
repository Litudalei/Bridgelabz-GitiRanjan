package queue;

public class Main2 {
    public static void main(String[] args) {

        MyQueue2 queue = new MyQueue2();

        queue.enqueue(56);
        queue.enqueue(30);
        queue.enqueue(70);

        System.out.println("Before Dequeue: ");
        queue.display();     // [56, 30, 70]

        int removed = queue.dequeue();
        System.out.println("Dequeued: " + removed); // 56

        System.out.println("After Dequeue: ");
        queue.display();     // [30, 70]
    }
}
