public class countOfTrees {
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

    public static int CountNodes(Node root){
        if(root==null){
            return 0;
        }

        int left = CountNodes(root.left);
        int right = CountNodes(root.right);
        return left+right+1;
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.right = new Node(5);
        root.left.left = new Node(4);
        root.right = new Node(3);
        root.right.left = new Node(7);
        root.right.right = new Node(6);
        root.right.right.right = new Node(9);
        root.right.right.right.right = new Node(10);


        System.out.println(CountNodes(root));
    }
}
