import java.util.ArrayDeque;
import java.util.Queue;

class MaxDepth {
    class TreeNode {
        TreeNode leftChild;
        TreeNode rightChild;

        TreeNode(TreeNode left, TreeNode right) {
            this.leftChild = left;
            this.rightChild = right;
        }
    }

    public static void main(String args[]) {

    }

    public int maxDepth(TreeNode node) {
        if (node == null)
            return 0;
        return 1 + Math.max(maxDepth(node.left), maxDepth(node.right));

    }

    class Node {
        TreeNode node;
        int depth;

        Node(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public int maxDepthv2(TreeNode root) {
        if (root == null)
            return 0;
        Queue<Node> deque = new ArrayDeque<>();
        deque.offer(new Node(root, 1));
        int maxAns = 0;
        while (!deque.isEmpty()) {
            Node current = deque.poll();
            maxAns = Math.max(maxAns, current.depth);

            if (current.node.leftChild != null)
                deque.add(new Node(current.node.leftChild, current.depth + 1));
            if (current.node.rightChild != null)
                deque.add(new Node(current.node.rightChild, current.depth + 1));
        }

        return maxAns;

    }

    // public static int maxDepth(TreeNode node){
    // if(node == null)
    // return 0;
    // return 1 + Math.max(
    // maxDepth(node.leftChild),
    // maxDepth(node.rightChild)
    // );
    // }
}