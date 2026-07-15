import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {

    List<Integer> res = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return res;
    }

    private void dfs(TreeNode root, int depth) {

        if (root == null)
            return;

        // First node visited at this depth
        if (depth == res.size()) {
            res.add(root.val);
        }

        // Visit right subtree first
        dfs(root.right, depth + 1);

        // Then visit left subtree
        dfs(root.left, depth + 1);
    }
}

public class BTreeRightSideView {

    public static void main(String[] args) {

        /*
                1
               / \
              2   3
               \    \
                5    4

        Input: [1,2,3,null,5,null,4]
        */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        Solution obj = new Solution();

        List<Integer> ans = obj.rightSideView(root);

        System.out.println(ans);
    }
}