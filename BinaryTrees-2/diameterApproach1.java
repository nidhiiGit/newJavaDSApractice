//O(n^2)
public class diameterApproach1 {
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

    public static int Height(Node root){
        if(root==null){
            return 0;
        }

        int leftH=Height(root.left);
        int rightH=Height(root.right);
        int maxH=Math.max(leftH,rightH)+1;

        return maxH;
    }

    public static int DiameterOfBT(Node fN){
        if(fN==null){
            return 0;
        }

        int lDia = DiameterOfBT(fN.left);
        int rDia = DiameterOfBT(fN.right);
        int leftH = Height(fN.left);
        int rightH = Height(fN.right);

        int selfDiameter = leftH+rightH;

        return Math.max(Math.max(lDia,rDia),selfDiameter);
    }
    public static void main(String[] args) {
        Node fN = new Node(1);
        fN.left = new Node(2);
        fN.right = new Node(3);
        fN.left.left = new Node(4);
        fN.left.right = new Node(5);
        fN.right.right = new Node(6);

        System.out.println("Diameter of this tree is "+DiameterOfBT(fN));
    }
}
