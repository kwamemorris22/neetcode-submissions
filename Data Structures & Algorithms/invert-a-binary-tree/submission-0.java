public class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        // swap the two children
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // do the same for each subtree
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}