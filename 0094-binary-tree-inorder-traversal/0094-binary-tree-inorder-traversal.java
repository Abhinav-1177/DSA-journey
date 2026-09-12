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
    public List<Integer> inorderTraversal(TreeNode root) {
        TreeNode curr=root;
        List<Integer> l= new ArrayList<>();
        while(curr!=null){
            if(curr.left==null){
                l.add(curr.val);
                curr=curr.right;
            }
            else{
                TreeNode Ip=curr.left;
                while(Ip.right!=null && Ip.right!=curr){
                    Ip=Ip.right;
                }

                if(Ip.right==null){
                    Ip.right=curr;
                    curr=curr.left;
                }
                else{
                    Ip.right=null;
                    l.add(curr.val);
                    curr=curr.right;
                }
            }
        }
        return l;
    }
}