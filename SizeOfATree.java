import java.util.LinkedList;
import java.util.Queue;

public class SizeOfATree {
    static int count=0;
    public static class Node{
        @SuppressWarnings("unused")
        int val;
        Node left;//null
        Node right;//null
        Node(int val){
            this.val = val;
        }
    }
    public static void preorder(Node root){
        if(root==null)return;
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    public static void bfs(Node root){//iterative way 
        Queue<Node> q = new LinkedList<>();
        if(root!=null)q.add(root);
        while(!q.isEmpty()){
            Node temp = q.peek();
            if(temp.left!=null){
                q.add(temp.left);
            }
            if(temp.right!=null){
                q.add(temp.right);
        }
         System.out.println((q.poll()).val);
    }
    }
    public static void printNthlevelNormal(Node root,int n){
        if(root==null)return;
        if(n==1){
            System.out.print(root.val + " ");
            return;
        }
        printNthlevelNormal(root.left, n-1);
        printNthlevelNormal(root.right, n-1);
    }
    public static void printNthlevelReverse(Node root,int n){
        if(root==null)return;
        if(n==1){
            System.out.print(root.val + " ");
            return;
        }
        printNthlevelReverse(root.right, n-1);
         printNthlevelReverse(root.left, n-1);

    }
    public static void inOrder(Node root){
        if(root==null)return;
        inOrder(root.left);
        System.out.println(root.val);
        inOrder(root.right);
    }
     public static void postOrder(Node root){
        if(root==null)return;
     postOrder(root.left);
        postOrder(root.right);
         System.out.println(root.val);
    }
    public static void size(Node root){
        if(root==null)return;
        count++;
        size(root.left);
        size(root.right);
    }
    public static int size1(Node root){
        if(root==null){
            return 0;
        }
      int x = size1(root.left) + size1(root.right) + 1;
      return x;
    }
    public static int height(Node root){
        if(root==null)return 0;
        if(root.left==null && root.right==null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));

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
       int x = size1(root);
       System.out.println(x);
    int level = 1 + height(root);
       for(int i=1;i<=level;i++){
        if(i%2==0){
            printNthlevelReverse(root, i);
        }
        else{
        printNthlevelNormal(root,i);
        }
       }
    // bfs(root);
    }
}
