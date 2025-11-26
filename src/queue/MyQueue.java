package queue;

import java.util.LinkedList;

public class MyQueue {

    private LinkedList<Integer> list = new LinkedList<>();

    
    public void enqueue(int data) {
        list.addLast(data);    
    }

    
    public int dequeue() {
        return list.removeFirst();
    }

    
    public int peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    
    public void display() {
        System.out.println("Queue : " + list);
    }
}
