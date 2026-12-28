public class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // count this node plus the deeper of the two subtrees
        return 1 + Math.max(leftDepth, rightDepth);
    }
}