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
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        TreeNode curr = root;
        int height = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            height++;
            for (int i = 0; i < size ; i++) {
                TreeNode parent = q.remove();
                if (parent.right != null) {
                    q.add(parent.right);
                }
                if (parent.left != null) {
                    q.add(parent.left);
                }
            }
        }
        return height;
    }
}
