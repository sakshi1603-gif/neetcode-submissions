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
    int maxPath = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        findMaxPath(root);
        return maxPath;
    }

    public int findMaxPath(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = findMaxPath(root.left);
        int right = findMaxPath(root.right);

        left = Math.max(0, left);
        right = Math.max(0, right);

        int path = left + root.val + right;

        maxPath = Math.max(maxPath, path);

        return root.val + Math.max(left, right);
    }
}

