package stack;

import java.util.LinkedList;

public class MyStack {
    private LinkedList<Integer> list = new LinkedList<>();

    public void push(int data) {
        list.add(data);        // Adds at the end → top of stack
    }

    public int pop() {
        return list.removeLast();  // Removes top
    }

    public int peek() {
        return list.getLast();     // Shows top
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
