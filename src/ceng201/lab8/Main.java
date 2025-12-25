package ceng201.lab8;

public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();

        int[] values = {64, 32, 128, 16, 48, 72, 150, 4, 36, 66, 87, 10, 114};
        for (int v : values) bt.addNode(v);

        System.out.println("In-Order (Ascending):");
        bt.printInOrder();
    }
}
