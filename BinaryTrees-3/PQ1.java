public class PQ1 {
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

    public static Boolean checkUnivalued(Node root, int Rdata){
        if(root==null){
            return true;
        }
        if(root.data != Rdata){
            // System.out.println("Not univalued");
            return false;
        }
        return checkUnivalued(root.left, Rdata) && checkUnivalued(root.right, Rdata);
    }
    public static void main(String[] args) {
        Node root = new Node(2);
        root.left = new Node(2);
        root.right = new Node(2);
        // root.left.left = new Node(5);
        root.left.right = new Node(2);

        if(checkUnivalued(root,root.data)){
            System.out.println("Univalued");
        }else{
            System.out.println("Not univalued");
        }
    }
}
