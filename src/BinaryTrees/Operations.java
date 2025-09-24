package BinaryTrees;

public class Operations {
    static void preOrder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    static void inOrder(Node root){
        if(root==null){
            return;
        }
        preOrder(root.left);
        System.out.print(root.val+" ");
        preOrder(root.right);
    }
    static void postOrder(Node root){
        if(root==null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val+" ");
    }
    static int sizeOf(Node root){
        if(root==null){
            return 0;
        }
        return 1+sizeOf(root.left)+sizeOf(root.right);
    }
    static int sumOf(Node root){
        if(root==null){
            return 0;
        }
        return root.val+sumOf(root.left)+sumOf(root.right);
    }
    static boolean contains(Node root, int target){
        if(root==null){
            return false;
        }
        if(root.val==target) return true;
        return contains(root.left, target) || contains(root.right, target);
    }
    static void nthLevel(Node root, int n){
        if(root==null){
            return;
        }
        if(n==1){
            System.out.print(root.val+" ");
        }
        nthLevel(root.left,n-1);
        nthLevel(root.right,n-1);
    }
}
