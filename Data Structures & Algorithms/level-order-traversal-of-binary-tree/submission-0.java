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
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int s = q.size();
            List<Integer> st = new ArrayList<>();
            for (int i = 0; i < s; i++) {
                TreeNode parent = q.remove();
                st.add(parent.val);
                if (parent.left != null) {
                    q.add(parent.left);
                }
                if (parent.right != null) {
                    q.add(parent.right);
                }
            }
            ans.add(st);
        }
        return ans;
    }
}
