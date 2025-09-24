package Trees;

import java.util.LinkedList;
import java.util.Queue;

public class Operations {
    public static class Traversal{
        public static void preOrder(Node root){
            if(root==null){
                return;
            }
            System.out.print(root.val+" ");
            preOrder(root.left);
            preOrder(root.right);
        }
        public static void inOrder(Node root){
            if(root==null){
                return;
            }
            inOrder(root.left);
            System.out.print(root.val+" ");
            inOrder(root.right);
        }
        public static void postOrder(Node root){
            if(root==null){
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.val+" ");
        }
    }
    public static void nthLevel(Node root, int n){
        if(root==null) return;
        if(n==1) System.out.print(root.val+" ");
        nthLevel(root.left, n-1);
        nthLevel(root.right, n-1);
    }
    public static void LevelOrderRec(Node root){
        int height = mathOp.heightOf(root);
        for(int i=1;i<=height;i++){
            nthLevel(root, i);
        }
    }
    public static void LevelOrderIterative(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            if(q.peek()!=null){
                if(q.peek().left!=null){
                    q.add(q.peek().left);
                }
                if(q.peek().right!=null){
                    q.add(q.peek().right);
                }
            }
            System.out.print(q.poll().val+" ");
        }
    }
}
