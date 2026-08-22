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
    // List<Integer> l1=new ArrayList<>();
    // List<Integer> l2=new ArrayList<>();

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p!=null || q!=null){
            if((q==null && p!=null) || (q!=null && p==null) || q.val!=p.val){
                return false;
            }
            else{
                return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
            }
        }
        return true;
    }
}