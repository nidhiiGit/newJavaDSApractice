public class PQ3 {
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

    public static void preorder(Node root){
        if(root==null){
            return;
        }

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node deleteNodes(Node root, int d){
        if(root==null){
            return null;
        }

        root.left = deleteNodes(root.left,d);
        root.right = deleteNodes(root.right,d);

        if(root.left==null && root.right==null && root.data==d){
            return null;
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(3);
        root.right.left = new Node(3);
        root.right.right = new Node(7);
        preorder(root);
        System.out.println();
        deleteNodes(root,3);
        System.out.println();
        preorder(root);

    }

}
