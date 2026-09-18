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
    List<List<Integer>> l=new ArrayList<>();
    List<Integer> temp=new ArrayList<>();
    public void dfs(TreeNode root, int targetSum){
        if(root==null) return ;
        temp.add(root.val);
        if(root.left==null && root.right==null){
            if( root.val==targetSum){
                l.add(new ArrayList<>(temp));
            }
        }
        else{
            dfs(root.left, targetSum-root.val);
            dfs(root.right, targetSum-root.val);
        }
        temp.remove(temp.size()-1);

    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root,targetSum);
        return l;
    }
}