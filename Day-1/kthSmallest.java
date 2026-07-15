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

    public int kthSmallest(TreeNode root, int k) {
        inorder(root);
        return res.get(k - 1);
    }

    public void inorder(TreeNode node) {

        if (node == null)
            return;

        inorder(node.left);
        res.add(node.val);
        inorder(node.right);
    }
}

public class kthSmallest {

    public static void main(String[] args) {

        /*
                 5
               /   \
              3     6
             / \
            2   4
           /
          1

        Inorder: 1 2 3 4 5 6
        */

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.left.left.left = new TreeNode(1);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        Solution obj = new Solution();

        int ans = obj.kthSmallest(root, k);

        System.out.println("The " + k + "th smallest element is: " + ans);

        sc.close();
    }
}