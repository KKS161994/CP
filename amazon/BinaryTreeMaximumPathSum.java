
public class BinaryTreeMaximumPathSum {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    int maxSum;

    public int maxPathSum(TreeNode root) {

        maxSum = root.val;
        int tempSum = maxSum(root);
        return Math.max(maxSum, tempSum);
    }

    private int maxSum(TreeNode root) {
        if (root == null)
            return 0;

        int leftSum = maxSum(root.left);
        int rightSum = maxSum(root.right);
        leftSum = leftSum < 0 ? 0 : leftSum;
        rightSum = rightSum < 0 ? 0 : rightSum;
        maxSum = Math.max(maxSum, leftSum + rightSum + root.val);
        return  root.val + Math.max(leftSum,rightSum);
    }

    public static void main(String[] args) {
        BinaryTreeMaximumPathSum sol = new BinaryTreeMaximumPathSum();

        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        System.out.println(sol.maxPathSum(root1));
        // Expected: 6

        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);

        System.out.println(sol.maxPathSum(root2));
        // Expected: 42

        TreeNode root3 = new TreeNode(-3);

        System.out.println(sol.maxPathSum(root3));
        // Expected: -3

        TreeNode root4 = new TreeNode(2);
        root4.left = new TreeNode(-1);

        System.out.println(sol.maxPathSum(root4));
        // Expected: 2

        TreeNode root5 = new TreeNode(-2);
        root5.left = new TreeNode(-1);

        System.out.println(sol.maxPathSum(root5));
        // Expected: -1
    }
}
