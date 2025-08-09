public class MaxOfATree {
     public static class Node{
        @SuppressWarnings("unused")
        int val;
        Node left;//null
        Node right;//null
        Node(int val){
            this.val = val;
        }
    }
    public static int Max(Node root){
        if(root==null)return Integer.MIN_VALUE;
        return Math.max(root.val, Math.max(Max(root.left),Max(root.right)));
    }
    public static void main(String[] args) {
         Node root = new Node(-8);
        Node a= new Node(-4);
        Node b= new Node(-10);
        root.left = a;
        root.right = b;
        Node c= new Node(-6);
        Node d= new Node(-7);
        a.left = c;
        a.right = d;
        Node e= new Node(-11);
        b.right = e;
        Node f = new Node(-15);
        e.left = f;
        System.out.println(Max(root));
    }
}
