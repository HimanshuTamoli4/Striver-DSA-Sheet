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
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer , Integer> mpp = new HashMap();
        for(int i=0;i<inorder.length;i++) mpp.put(inorder[i],i);
        return buildTree(inorder , 0 , inorder.length-1 , postorder ,0, postorder.length-1,mpp);
    
    }
    public TreeNode buildTree(int[] inorder , int iS ,int iE , int[] postorder , int pS, int pE , Map<Integer , Integer> mpp ){
       if(iS>iE || pS>pE) return null ;
       TreeNode root = new TreeNode(postorder[pE]);
       int inRoot = mpp.get(root.val);
       int left = inRoot - iS;
       root.left =  buildTree(inorder , iS , inRoot-1 , postorder ,pS, pS+left -1  ,mpp);
       root.right = buildTree(inorder ,  inRoot+1 ,iE, postorder , pS+left , pE-1  ,mpp);
       return root;
    } 
}