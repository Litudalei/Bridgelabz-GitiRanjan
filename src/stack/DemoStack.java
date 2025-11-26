package stack;

import java.util.LinkedList;

public class DemoStack {
    private LinkedList<Integer> list = new LinkedList<>();

    // Push: internally uses add()
    public void push(int data) {
        list.add(data);      // adds at the end
        System.out.println(data + " pushed to stack");
    }

    // Pop: removes last element
    public int pop() {
        return list.removeLast();
    }

    // Peek: checks top element
    public int peek() {
        return list.getLast();
    }

    // Display stack
    public void display() {
        System.out.println("Stack: " + list);
    }
}
