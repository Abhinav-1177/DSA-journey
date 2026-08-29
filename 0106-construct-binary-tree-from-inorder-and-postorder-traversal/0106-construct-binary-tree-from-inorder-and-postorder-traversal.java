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
    TreeNode splitTree(int[] inorder, int[] postorder, Map<Integer,Integer> m, int inStart, int inEnd, int postStart, int postEnd){
        if(inStart>inEnd) return null;

        TreeNode root=new TreeNode(postorder[postEnd]);
        int mid=m.get(postorder[postEnd]);
        int leftSize=mid-inStart;
        int rightSize=inEnd-mid;
        
        root.left=splitTree(inorder, postorder, m, inStart, mid-1, postStart, postStart+leftSize-1);
        root.right=splitTree(inorder, postorder, m, mid+1, inEnd, postEnd-rightSize, postEnd-1);

        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            m.put(inorder[i], i);
        }

        return splitTree(inorder,postorder, m, 0, inorder.length-1, 0, postorder.length-1);
    }
}