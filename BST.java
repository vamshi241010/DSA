import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BST {

    private static void delete(Node root, int target) {
        if(root==null)return;
        if(root.val>target){
            if(root.left==null)return;
            if(root.left.val==target){
                root.left=null;
            }
            else{
                delete(root.left, target);
            }
        }
        else{
            if(root.right==null)return;
            if(root.right.val==target)root.right=null;
            else delete(root.right, target);
        }
    }
     private static void delete1(Node root, int target) {
        if(root==null)return;
        if(root.val>target){
            if(root.left==null)return;
            if(root.left.val==target){
               Node l=root.left;
               if(l.left==null && l.right==null)root.left=null;
               else if(l.left==null && l.right!=null)root.left = l.right;
               else root.left = l.left;
            }
            
            else  delete1(root.left, target);
            
        }
        else{
            if(root.right==null)return;
            if(root.right.val==target){
                Node l = root.right;
                if(l.right==null && l.left==null)root.right=null;
                else if(l.left==null && l.right!=null)root.right = l.right;
                else root.right = l.left;
            }
            
            else delete1(root.right, target);
        }
    }
    public static class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val = val;
        }
    }
    public static void preOrder(Node root){
        if(root==null)return;
        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
      public static void postOrder(Node root){
        if(root==null)return; 
        postOrder(root.left); 
        postOrder(root.right);
              System.out.print(root.val + " ");
    }
    public static void InOrder(Node root,List<Integer> a){
        if(root==null)return; 
        InOrder(root.left,a); 
        a.add(root.val);
        InOrder(root.right,a);      
    }
    public static int height(Node root){
        if(root==null)return 0;
        if(root.left == null && root.right==null)return 0;
        return 1 + Math.max(height(root.left), height(root.right));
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
    public static void main(String[] args) {
        String [] arr = {"50","20","60","17","34","55","89","10","","28","","","","70","","","14"};
        Node root = constructBFS(arr);
    //     preOrder(root);
    //     System.out.println();
    //    delete1(root,10);
    //     preOrder(root);
    List<Integer> a = new ArrayList<>();
       InOrder(root,a);
       for(int i=0;i<a.size();i++)
       System.out.print(a.get(i) + " ");
       System.out.println();
       int x = a.indexOf(28);
       System.out.printf("predecessor is %d",a.get(x-1));
       System.out.println();
       System.out.printf("sucessor is %d",a.get(x+1));
    }
}
