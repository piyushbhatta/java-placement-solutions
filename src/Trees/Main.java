package Trees;

public class Main {
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2); Node b = new Node(3); root.left=a; root.right=b;
        Node c = new Node(4); Node d = new Node(5); a.left=c; a.right=d;
        Node e = new Node(6); Node f = new Node(7); b.left=e; b.right=f;
        Node g = new Node(8); Node h = new Node(9); c.left=g; f.right=h;
//        System.out.println(mathOp.heightOf(root));
//        Operations.Traversal.preOrder(root); System.out.println();
//        Operations.Traversal.inOrder(root);System.out.println();
//        Operations.Traversal.postOrder(root);System.out.println();
//        Operations.nthLevel(root, 3);

        Operations.LevelOrderRec(root);
        System.out.println();
        Operations.LevelOrderIterative(root);
    }
}
