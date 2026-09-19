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

    int total = 0;

    void findPath(TreeNode root, long sum, int targetSum,
                  HashMap<Long, Integer> m) {

        if (root == null) return;

        sum += root.val;

        if (m.containsKey(sum - targetSum)) {
            total += m.get(sum - targetSum);
        }

        m.put(sum, m.getOrDefault(sum, 0) + 1);

        findPath(root.left, sum, targetSum, m);
        findPath(root.right, sum, targetSum, m);

        // Backtracking
        m.put(sum, m.get(sum) - 1);
    }

    public int pathSum(TreeNode root, int targetSum) {

        total = 0;

        if (root == null) return 0;

        HashMap<Long, Integer> m = new HashMap<>();

        m.put(0L, 1);

        findPath(root, 0L, targetSum, m);

        return total;
    }
}