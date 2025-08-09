import java.util.LinkedList;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class InorderPreAndSucTree {
   static int pred = -1;
    static int succ = -1;
    static Node temp = null;
    static boolean flag = false;
     public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val = val;
        }
    }
     public static Node constructBFS(String[] arr) {
    if (arr.length == 0 || arr[0].equals("")) return null;

    Node root = new Node(Integer.parseInt(arr[0]));
    Queue<Node> q = new LinkedList<>();
    
    q.add(root);
    int i = 1;

    while (i < arr.length && !q.isEmpty()) {
        Node curr = q.poll();

        // Left child
        if (i < arr.length && !arr[i].equals("")) {
            Node left = new Node(Integer.parseInt(arr[i]));
            curr.left = left;
            q.add(left);
        }
        i++;

        // Right child
        if (i < arr.length && !arr[i].equals("")) {
            Node right = new Node(Integer.parseInt(arr[i]));
            curr.right = right;
            q.add(right);
        }
        i++;
    }

    return root;
}
    public static void preOrder(Node root,int val){
        if(root==null)return;
        if(root.val==val)
        preOrder(root.left,val);
        preOrder(root.right,val);
    }
    public static void InOrder(Node root,int val){
        if(root==null)return; 
        InOrder(root.left,val); 
        if(temp==null)temp = root;
        else{
        if(root.val==val){
            pred = temp.val;
            flag = true;
        }
        else if(flag==true && root.val>val){
            succ = root.val;
            flag = false;
        }
        else{
            temp = root;
        }
    }
        InOrder(root.right,val);      
    }
    public static void main(String[] args) {
     String[] a = {"50", "30", "70", "20", "40", "60", "80"};  
   Node root = constructBFS(a);
   int val = 50;
   InOrder(root,val);
   System.out.println(pred);
   System.out.println(succ);
   
   int x =Integer.MAX_VALUE;
//    Node r = new Node();
    }
}