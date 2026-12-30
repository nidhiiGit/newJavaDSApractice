public class sumTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static int transformToSumTree(Node root){
        if(root==null){
            return 0;
        }

        int leftSum = transformToSumTree(root.left);
        int rightSum = transformToSumTree(root.right);

        int sendVal = root.data;
        int leftD = root.left == null ? 0: root.left.data;
        int rightD = root.right == null ? 0:root.right.data;
        root.data = leftD + rightD  + leftSum+ rightSum ;
        return sendVal;
    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        preorder(root);
        transformToSumTree(root);
        System.out.println();
        preorder(root);
    }
}
