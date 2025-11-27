package part2;

class BinaryTree {

    Node root;

    
    public void add(int key) {
        root = insert(root, key);
    }

    private Node insert(Node current, int key) {
        if (current == null) return new Node(key);

        if (key < current.key)
            current.left = insert(current.left, key);
        else if (key > current.key)
            current.right = insert(current.right, key);

        return current;
    }

    
    public int size() {
        return countNodes(root);
    }

    private int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    
    public void printInOrder() {
        print(root);
        System.out.println();
    }

    private void print(Node node) {
        if (node != null) {
            print(node.left);
            System.out.print(node.key + " ");
            print(node.right);
        }
    }
}
