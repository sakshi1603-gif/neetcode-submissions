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
public class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        helperfn1(root, sb);
        return sb.toString();
    }

    private void helperfn1(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("# ");
            return;
        }

        sb.append(root.val).append(" ");
        helperfn1(root.left, sb);
        helperfn1(root.right, sb);
    }
    int i;

    public TreeNode deserialize(String data) {
        String[] ch = data.split(" ");
        i = 0;
        return helperfn2(ch);
    }

    private TreeNode helperfn2(String[] ch) {

        if (ch[i].equals("#")) {
            i++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(ch[i]));
        i++;

        root.left = helperfn2(ch);
        root.right = helperfn2(ch);

        return root;
    }
}
