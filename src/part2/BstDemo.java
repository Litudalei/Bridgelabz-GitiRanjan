package part2;

class BstDemo {

    Node root;

    
    public void add(int key) {
        root = insert(root, key);
    }

    private Node insert(Node current, int key) {
        if (current == null)
            return new Node(key);

        if (key < current.key)
            current.left = insert(current.left, key);
        else if (key > current.key)
            current.right = insert(current.right, key);

        return current;
    }

    
    public void print() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }
}
