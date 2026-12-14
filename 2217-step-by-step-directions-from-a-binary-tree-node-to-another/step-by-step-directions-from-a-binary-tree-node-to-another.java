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
    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder sPath = new StringBuilder();
        StringBuilder dPath = new StringBuilder();

        findPath(root, startValue, sPath);
        findPath(root, destValue, dPath);

        sPath.reverse();
        dPath.reverse();

        int i = 0;
        while (i < sPath.length() && i < dPath.length() && sPath.charAt(i) == dPath.charAt(i)) {
            i++;
        }

        StringBuilder res = new StringBuilder();
        for (int j = i; j < sPath.length(); j++) {
            res.append('U');
        }
        res.append(dPath.substring(i));

        return res.toString();
    }

    private boolean findPath(TreeNode node, int target, StringBuilder path) {
        if (node == null) {
            return false;
        }
        if (node.val == target) {
            return true;
        }
        if (findPath(node.left, target, path)) {
            path.append('L');
            return true;
        }
        if (findPath(node.right, target, path)) {
            path.append('R');
            return true;
        }
        return false;
    }
}