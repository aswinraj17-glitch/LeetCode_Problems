class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
        left = null;
        right = null;
    }
}

class Solution {

    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {

        // Empty tree is always valid
        if (node == null)
            return true;

        // Current node must be within (min, max)
        if (node.val <= min || node.val >= max)
            return false;

        // Check left and right subtrees
        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }
}

public class BinarySearchTree {

    public static void main(String[] args) {

        // Constructing tree:
        //
        //       2
        //      / \
        //     1   3
        //

        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);

        Solution obj = new Solution();

        boolean ans = obj.isValidBST(root);

        System.out.println(ans);
    }
}