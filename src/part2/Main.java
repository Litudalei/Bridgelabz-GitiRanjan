package part2;

public class Main {
    public static void main(String[] args) {

       BstDemo bst = new BstDemo();

        bst.add(56);  // root
        bst.add(30);  // goes left
        bst.add(70);  // goes right

        System.out.println("BST InOrder:");
        bst.print();  // Output: 30 56 70
    }
}
