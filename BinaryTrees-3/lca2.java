public class lca2 {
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
    public static Node lca(Node root, int p, int q){
        if(root==null || root.data==p || root.data==q){
            return root;
        }

        Node leftlca = lca(root.left,p,q);
        Node rightlca = lca(root.right,p,q);

        if(leftlca==null){
            return rightlca;
        }
        if(rightlca==null){
            return leftlca;
        }
        return root;
    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        int p=4, q=6;
        System.out.println(lca(root, p, q).data);
    }
}
