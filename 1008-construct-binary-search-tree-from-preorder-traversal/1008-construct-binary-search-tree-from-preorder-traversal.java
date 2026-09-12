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
    TreeNode root=null;
    TreeNode buildTree(TreeNode root, int data){
        if(root==null) return new TreeNode(data);
        else if(root.val<data){
            root.right=buildTree(root.right,data);
        }
        else if(root.val>data){
            root.left=buildTree(root.left,data);
        }
        return root;

    }

    public TreeNode bstFromPreorder(int[] preorder) {

        for(int i:preorder){
            root=buildTree(root,i);
        }
        return root;
    }
}