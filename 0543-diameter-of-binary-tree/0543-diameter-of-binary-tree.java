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
    int height(TreeNode root){
        if(root==null)  return 0;
        int l=height(root.left);
        int r=height(root.right);
        return Math.max(l,r) +1;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null)  return 0;
        int l=diameterOfBinaryTree(root.left);
        int r=diameterOfBinaryTree(root.right);
        int curr=height(root.left)+height(root.right);
        return Math.max(Math.max(l,r),curr);
    }
}