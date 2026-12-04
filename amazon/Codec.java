
import java.lang.ProcessBuilder.Redirect.Type;
import java.lang.classfile.ClassFile.Option;
import java.util.*;

import org.w3c.dom.Node;

public class Codec {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public String serialize(TreeNode root) {
        if (root == null)
            return "";
        Queue<TreeNode> bfsQueue = new LinkedList<>();
        StringBuilder result = new StringBuilder();
        TreeNode tempNode;
        bfsQueue.add(root);
        int lastNonNullEnd = 0;

        // result.append(root.val);
        while (!bfsQueue.isEmpty()) {
            int levelSize = bfsQueue.size();
            int count = 0;
            while (count < levelSize) {
                count++;
                tempNode = bfsQueue.poll();
                if (tempNode == null) {
                    result.append(",null");
                    continue;
                }
                result.append("," + tempNode.val);
                lastNonNullEnd = result.length();
                bfsQueue.add(tempNode.left);
                bfsQueue.add(tempNode.right);
            }
        }
        // Your implementation
        result.setLength(lastNonNullEnd);
  
        
        return result.substring(1);
    }

    enum TYPE {
        LEFT,
        RIGHT,
    }

    class DeserialiserNode {
        int count;
        TreeNode node;
        TYPE type;

        DeserialiserNode(int count, TreeNode node, TYPE type) {
            this.count = count;
            this.node = node;
            this.type = type;
        }
    }

    public TreeNode deserialize(String data) {
        // Your implementation
        if (data == null || data.equals("")) {
            return null;
        }
        String[] tree = data.split(",");
        DeserialiserNode tempDeserialisedNode = null;
        TreeNode head = new TreeNode(Integer.parseInt(tree[0]));
        TreeNode tempTreeNode = head;

        ArrayDeque<DeserialiserNode> bfsQDeque = new ArrayDeque<>();
        int tempCount = 1;
        bfsQDeque.add(new DeserialiserNode(tempCount++, tempTreeNode, TYPE.LEFT));
        bfsQDeque.add(new DeserialiserNode(tempCount++, tempTreeNode, TYPE.RIGHT));
        while (!bfsQDeque.isEmpty()) {
            int size = bfsQDeque.size();
            int count = 0;
            while (count < size) {
                tempDeserialisedNode = bfsQDeque.pollFirst();
                tempTreeNode = tempDeserialisedNode.node;
                count++;
                int currentIndex = tempDeserialisedNode.count;
                if(currentIndex>tree.length-1) continue;
                if (tree[currentIndex].equals("null")) {
                    if (tempDeserialisedNode.type == TYPE.LEFT) {
                        tempTreeNode.left = null;
                        continue;
                    }
                    tempTreeNode.right = null;
                    continue;
                }
                TreeNode newNode = new TreeNode(Integer.parseInt(tree[currentIndex]));

                if (tempDeserialisedNode.type == TYPE.LEFT) {
                    tempTreeNode.left = newNode;
                } else {
                    tempTreeNode.right = newNode;
                }
                if (tempCount < tree.length) {
                    bfsQDeque.add(new DeserialiserNode(tempCount++, newNode, TYPE.LEFT));

                }
                if (tempCount < tree.length) {
                    bfsQDeque.add(new DeserialiserNode(tempCount++, newNode, TYPE.RIGHT));
                }

            }
        }

        return head;
    }


public TreeNode deserializev2(String data) {
    if (data == null || data.isEmpty()) {
        return null;
    }

    String[] values = data.split(",");

    TreeNode root = new TreeNode(
        Integer.parseInt(values[0])
    );

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    int index = 1;

    while (!queue.isEmpty() && index < values.length) {
        TreeNode parent = queue.poll();

        // Left child
        if (index < values.length) {
            String left = values[index++];

            if (!left.equals("null")) {
                parent.left = new TreeNode(
                    Integer.parseInt(left)
                );
                queue.offer(parent.left);
            }
        }

        // Right child
        if (index < values.length) {
            String right = values[index++];

            if (!right.equals("null")) {
                parent.right = new TreeNode(
                    Integer.parseInt(right)
                );
                queue.offer(parent.right);
            }
        }
    }

    return root;
}


    static boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }

        return a.val == b.val
                && sameTree(a.left, b.left)
                && sameTree(a.right, b.right);
    }

    static void test(Codec codec, TreeNode root) {
        String encoded = codec.serialize(root);
        TreeNode decoded = codec.deserialize(encoded);

        // System.out.println(
        //         "Serialized: " + encoded);

        System.out.println(
        "Round-trip valid: " + codec.serialize(decoded));
    }

    public static void main(String[] args) {
        Codec codec = new Codec();

        // Test 1
        TreeNode a = new TreeNode(1);
        a.left = new TreeNode(2);
        a.right = new TreeNode(3);
        a.right.left = new TreeNode(4);
        a.right.right = new TreeNode(5);
        test(codec, a);

        // Test 2: Empty tree
        test(codec, null);

        // Test 3: Negative values
        TreeNode b = new TreeNode(-10);
        b.left = new TreeNode(20);
        b.right = new TreeNode(-30);
        test(codec, b);

        // Test 4: Single node
        test(codec, new TreeNode(42));

        // Test 5: Uneven tree
        TreeNode c = new TreeNode(1);
        c.right = new TreeNode(2);
        c.right.left = new TreeNode(3);
        test(codec, c);
    }
}
