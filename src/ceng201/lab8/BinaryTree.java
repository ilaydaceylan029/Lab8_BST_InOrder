package ceng201.lab8;

public class BinaryTree {
    Node root;

    // addNode
    public void addNode(int data) {
        root = addRec(root, data);
    }

    private Node addRec(Node current, int data) {
        if (current == null) return new Node(data);

        if (data < current.data) current.left = addRec(current.left, data);
        else if (data > current.data) current.right = addRec(current.right, data);

        return current;
    }

    // searchNode
    public boolean searchNode(int data) {
        return searchRec(root, data) != null;
    }

    private Node searchRec(Node current, int data) {
        if (current == null || current.data == data) return current;
        if (data < current.data) return searchRec(current.left, data);
        return searchRec(current.right, data);
    }

    // removeNode (standart BST delete)
    public void removeNode(int data) {
        root = removeRec(root, data);
    }

    private Node removeRec(Node current, int data) {
        if (current == null) return null;

        if (data < current.data) current.left = removeRec(current.left, data);
        else if (data > current.data) current.right = removeRec(current.right, data);
        else {
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;

            Node succ = minNode(current.right);
            current.data = succ.data;
            current.right = removeRec(current.right, succ.data);
        }
        return current;
    }

    private Node minNode(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // ===== EXERCISE 1: In-Order Traversal =====
    public void printInOrder() {
        printInOrder(root);
        System.out.println();
    }

    private void printInOrder(Node current) {
        if (current == null) return;
        printInOrder(current.left);
        System.out.print(current.data + " ");
        printInOrder(current.right);
    }
}
