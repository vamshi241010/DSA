import javax.swing.tree.TreeNode;

class Solution {
  public boolean contains(TreeNode root,TreeNode node){
    if(root==null)return false;
    if(root==node)return true;
    return contains(root.left,node) || contains(root.right,node);
  }
  public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
      if(root==null)return null;
        if(p==q)return p;
        if(p==root || q==root)return root;
        boolean leftp = contains(root.left,p);
        boolean rightq = contains(root.right,q);
        if(leftp && rightq || !leftp && !rightq){
            return root;
        }
        if(leftp&&rightq == false){
            return lowestCommonAncestor(root.left,p,q);
        }
         if(leftp==false&&rightq){
           return lowestCommonAncestor(root.right,p,q);
        }
        return root;
         }
    
 
  public class TreeNode {
      int val;
     TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
 }
 
    }