package stack;
public class MainDemo {
    public static void main(String[] args) {

        DemoStack stack = new DemoStack();

        stack.push(70);
        stack.push(30);
        stack.push(56);

        stack.display(); // Output: [70, 30, 56]
    }
}

