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
    boolean checkIdentical(TreeNode root, TreeNode subRoot){
        if(root==null || subRoot==null) return root==subRoot;
        return checkIdentical(root.left , subRoot.left) && checkIdentical(root.right, subRoot.right) && root.val==subRoot.val;
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root==null ) return false;
        if(subRoot==null ) return true;

        if(root.val==subRoot.val && checkIdentical(root,subRoot)){
           return true;
        }

        return isSubtree(root.left,subRoot) || isSubtree(root.right, subRoot);
        
    }
}