package ht_lr6.main;
enum Color {
    RED,
    BLACK
}
public class Node {
    int data;
    Color color;
    Node left;
    Node right;
    Node parent;
    public Node(int data) {
        this.data = data;
        this.color = Color.RED;
    }
}