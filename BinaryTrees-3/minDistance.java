public class minDistance {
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

    public static int lcaDist(Node root , int n){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;
        }

        int leftDistance = lcaDist(root.left, n);
        int rightDistance = lcaDist(root.right, n);

        if(leftDistance==-1 && rightDistance==-1){
            return -1;
        }else if(leftDistance==-1){
            return rightDistance+1;
        }else if(rightDistance==-1){
            return leftDistance+1;
        }
        return -1;
    }

    public static void minimumDistance(Node root, int p, int q){
        Node lca = lca(root,p,q);
        int distanceP = lcaDist(lca,p);
        int distanceQ = lcaDist(lca,q);

        System.out.println(distanceP+distanceQ);
    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        int p=4, q=3;
        minimumDistance(root,p,q);
    }
}
