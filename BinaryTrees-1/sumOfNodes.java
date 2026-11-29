public class sumOfNodes {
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

    public static int Sum(Node root){
        if(root==null){
            return 0;
        }

        int lh = Sum(root.left);
        int rh = Sum(root.right);
        int ans = (lh+rh)+root.data;

        return ans;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.right = new Node(5);
        root.left.left = new Node(4);
        root.right = new Node(3);
        root.right.right = new Node(6);

        System.out.println(Sum(root));
    }
}
