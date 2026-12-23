import java.util.ArrayList;
import java.util.List;

public class LCA {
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
    public static Boolean getPath(List<Node> path , Node root, int n){
        if(root==null){
            return false;
        }
        path.add(root);

        if(root.data==n){
            return true;
        }
        Boolean foundLeft = getPath(path, root.left, n);
        Boolean foundRight = getPath(path, root.right, n);

        if(foundLeft || foundRight){
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }
    public static Node LowestCommonAncestor(Node root, int p, int q){
        List<Node> pathP = new ArrayList<>();
        List<Node> pathQ = new ArrayList<>();

        getPath(pathP, root, p);
        getPath(pathQ, root, q);

        int i=0;
        for(; i<pathP.size() && i<pathQ.size(); i++){
            if(pathP.get(i) != pathQ.get(i)){
                break;
            }
        }

        Node lca = pathP.get(i-1);
        return lca;
    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        int p=4, q=5;
        System.out.println(LowestCommonAncestor(root, p, q).data);
    }
}
