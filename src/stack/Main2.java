package stack;



public class Main2{
    public static void main(String[] args) {

        MyStack stack = new MyStack();

        // Initial pushes
        stack.push(70);
        stack.push(30);
        stack.push(56);

        // Peek top element
        System.out.println("Top Element (Peek): " + stack.peek()); 
        // Output → 56

        // Pop till empty
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
    }
}

