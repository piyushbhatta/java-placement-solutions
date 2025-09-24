package BinaryTrees;

public class Main {
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);Node b = new Node(3); root.left=a; root.right=b;
        Node c = new Node(4);Node d = new Node(5); a.left=c; a.right=d;
        Node e = new Node(6);Node f = new Node(7); b.left=e; b.right=f;
        Node g = new Node(9); Node h = new Node(10); c.left=g; f.right=h;

        Operations.preOrder(root);
        System.out.println();
        Operations.inOrder(root);
        System.out.println();
        Operations.postOrder(root);
        System.out.println();
        System.out.println(Operations.sizeOf(root));
        System.out.println(Operations.sumOf(root));
        System.out.println(Operations.contains(root, 10));
        Operations.nthLevel(root,3);
    }
}
