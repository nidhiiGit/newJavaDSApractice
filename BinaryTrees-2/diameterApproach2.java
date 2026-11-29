//O(n);
public class diameterApproach2 {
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

    static class Info{
        int diameter;
        int height;

        Info(int diameter, int height){
            this.height=height;
            this.diameter=diameter;
        }
    }

    public static Info diameterOfTree(Node root){
        if(root==null){
            return new Info(0, 0);
        }

        Info leftInfo= diameterOfTree(root.left);
        Info rightInfo= diameterOfTree(root.right);
        int selfD = Math.max(Math.max(leftInfo.diameter,rightInfo.diameter), (leftInfo.height+rightInfo.height)); 
        
        int height = Math.max(leftInfo.height, rightInfo.height)+1;

        return new Info(selfD,height);
    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        System.out.println(diameterOfTree(root).diameter);
    }    
}
