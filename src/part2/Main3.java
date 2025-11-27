package part2;

public class Main3 {

    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        
        int[] values = {56, 30, 70, 22, 40, 60, 95, 11, 25, 65, 3, 16, 63};

        for (int v : values) {
            tree.add(v);
        }

        
        System.out.println("InOrder Traversal:");
        tree.printInOrder();

        
        System.out.println("Total nodes in tree = " + tree.size());
    }
}

