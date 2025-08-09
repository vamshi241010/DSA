public class DeleteNodeBST {
public static class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
    public static int  height(Node root){
        if(root==null || root.left==null && root.right==null)return 0;
        return 1 + Math.max(height(root.left),height(root.right));
    }
    public static void printNthLevel(Node root,int n){
        if(root==null)return;
        if(n==1){
            System.out.print(root.val+" ");
            return;
        }
        printNthLevel(root.left, n-1);
        printNthLevel(root.right, n-1);
    }
    public static void main(String[] args) {
         Node root = new Node(1);
        Node a= new Node(2);
        Node b= new Node(3);
        root.left = a;
        root.right = b;
        Node c= new Node(4);
        Node d= new Node(5);
        a.left = c;
        a.right = d;
        Node e= new Node(7);
        b.right = e;
        Node f = new Node(6);
        b.left = f;
        int size = 1 + height(root);
        System.out.println(size);
        for(int i=1;i<=size;i++){
            printNthLevel(root, i);
            System.out.println();
        }
    }
}
