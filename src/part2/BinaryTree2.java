package part2;

class BinaryTree2 {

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

  
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node current, int key) {
        if (current == null)
            return false;  

        if (current.key == key)
            return true;   

        if (key < current.key)
            return searchRec(current.left, key); 

        return searchRec(current.right, key);     
    }
}

