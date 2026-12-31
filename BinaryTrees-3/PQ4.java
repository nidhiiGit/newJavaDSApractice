import java.util.*;
public class PQ4 {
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

    List<Node> ans = new ArrayList<>();
    HashMap<String,Integer> map = new HashMap<>();

    public List<Node> findDuplicateSubTrees(Node root){
        find(root);
        return ans;
    }

    public String find(Node root){
        if(root==null){
            return "#";
        }

        String leftN = find(root.left);
        String rightN = find(root.right);

        String curr = root.data+"," +leftN+"," +rightN;

        map.put(curr, map.getOrDefault(curr,0)+1);

        if(map.get(curr)==2){
            ans.add(root);
        }
        return curr;
    }

    public void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.left = new Node(2);
        root.right.left.left = new Node(4);
        root.right.right = new Node(4);

        findDuplicateSubTrees(root);
        for(Node l:ans){
            System.out.print(l.data+ " ");
        }
    }
}
