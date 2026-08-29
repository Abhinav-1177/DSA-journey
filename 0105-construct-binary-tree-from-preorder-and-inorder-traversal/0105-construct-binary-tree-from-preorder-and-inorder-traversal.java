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
    TreeNode splitTree(int[] preorder,Map<Integer,Integer> m, int idx,int start,int end ){
        TreeNode root=new TreeNode(preorder[idx]);

        int mid=m.get(preorder[idx]);
        if(mid>start){
            root.left=splitTree(preorder,m,idx+1,start, mid-1);
        }
        if(mid<end){
            root.right=splitTree(preorder,m, idx+mid-start+1, mid+1,end);
        }
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            m.put(inorder[i],i);
        }
        return splitTree(preorder,m,0,0,inorder.length-1);
    }
    
}