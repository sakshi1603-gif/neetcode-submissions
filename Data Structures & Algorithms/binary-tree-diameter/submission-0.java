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
    int maxpath = 0;
    public int diameteroftree(TreeNode root){
        if(root== null){
            return 0;
        }
        int pathR = diameteroftree(root.right);
        int pathL = diameteroftree(root.left);
        maxpath=Math.max(maxpath , pathR + pathL);
        return 1+ Math.max(pathR , pathL);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        diameteroftree(root);
        return maxpath;
    }
}
