package Trees;

public class mathOp {
    public static int heightOf(Node root){
        if(root==null) return 0;
        return 1+Math.max(heightOf(root.left), heightOf(root.right));
    }
}
