public class Solution {
    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        depth(root);
        return diameter;
    }

    private int depth(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int left = depth(node.left);
        int right = depth(node.right);

        // longest path that bends at this node, counted in edges
        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }
}