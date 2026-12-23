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
    private int matchingNodeCount = 0;

    public int averageOfSubtree(TreeNode root) {
        calculateSubtreeData(root);
        return matchingNodeCount;
    }

    private int[] calculateSubtreeData(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] leftSubtree = calculateSubtreeData(node.left);
        int[] rightSubtree = calculateSubtreeData(node.right);

        int totalSum = leftSubtree[0] + rightSubtree[0] + node.val;
        int totalCount = leftSubtree[1] + rightSubtree[1] + 1;

        if (node.val == totalSum / totalCount) {
            matchingNodeCount++;
        }

        return new int[]{totalSum, totalCount};
    }
}