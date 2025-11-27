package part2;

public class MainDemo {

    public static void main(String[] args) {

        BinaryTree2 tree = new BinaryTree2();

        
        int[] values = {56, 30, 70, 22, 40, 60, 95, 11, 25, 65, 3, 16, 63};

        for (int v : values)
            tree.add(v);

        
        int searchKey = 63;
        boolean found = tree.search(searchKey);

        if (found)
            System.out.println(searchKey + " is present in the Binary Tree.");
        else
            System.out.println(searchKey + " is NOT present in the Binary Tree.");
    }
}
