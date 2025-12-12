/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 public class BSTIterator{
           Stack<TreeNode> st = new Stack();
        // reverse-true-before
        // reversed-false-after
        boolean reverse = true;
          public BSTIterator(TreeNode root, boolean isreverse) {
            reverse = isreverse;

          pushAll(root);    
  }
  
  public int next() {
      TreeNode node = st.pop();
     if(reverse == false){
         if(node.right!=null) pushAll(node.right);
     }
       else{
         if(node.left!=null) pushAll(node.left);
     }
      return node.val;
  }
  
  public boolean hasNext() {
     return !st.empty();
  }
  public void pushAll(TreeNode root){
      TreeNode curr = root;
      while(curr!=null){
         st.push(curr);
        if(reverse == false) curr = curr.left;
        else curr = curr.right;
        
      }
  }
 }
class Solution {
    public boolean findTarget(TreeNode root, int k) {
        if(root == null) return false ;
        
        BSTIterator l = new BSTIterator(root, false);// next
       BSTIterator r = new BSTIterator(root, true);   // before 
        int i = l.next();
        int j = r.next();
        
        while(i<j){
            if(i+j==k) return true;
            else if(i+j<k) i = l.next();
            else j = r.next();

        }
  return false;
    }
}