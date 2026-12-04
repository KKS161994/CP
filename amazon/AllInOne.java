
import java.util.*;

class AllInOne {

    public class Node {
        int count;
        Set<String> values;
        Node next;
        Node prev;

        Node(int count, Node next, Node prev) {
            this.count = count;
            this.values = new HashSet<>();
            this.prev = prev;
            this.next = next;
        }
    }

    Map<Integer, Node> countToNode;
    Map<String, Integer> wordToCount;
    Node head, tail;

    AllInOne() {
        countToNode = new HashMap<>();
        wordToCount = new HashMap<>();
        head = new Node(0, null, null);
        tail = new Node(0, null, null);
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        int count = wordToCount.getOrDefault(key, 0);
        wordToCount.put(key, count + 1);
        int newCount = count+1;
        if (count == 0) {
            if (!countToNode.containsKey(newCount)) {
                createNextNode(head);
            }
            countToNode.get(newCount).values.add(key);
            return;
        }
        Node node = countToNode.get(count);
        if (!countToNode.containsKey(newCount)) {
            createNextNode(node);
        }
        countToNode.get(newCount).values.add(key);
        node.values.remove(key);
        removeNodeIfEmpty(node);        
    }

    public void dec(String key) {
        // Implement
        if (!wordToCount.containsKey(key))
            return;

        int count = wordToCount.get(key);
        Node node = countToNode.get(count);
        if (count == 1) {
            wordToCount.remove(key);
            node.values.remove(key);
            removeNodeIfEmpty(node);
            return;
        }

        wordToCount.put(key, count - 1);
        if (!countToNode.containsKey(count - 1)) {
            createPrevNode(node);
        }

        countToNode.get(count - 1).values.add(key);
        node.values.remove(key);
        removeNodeIfEmpty(node);

    }

    private void createNextNode(Node node) {
        
        Node tempnode = new Node(node.count +1, node.next, node);
        node.next.prev = tempnode;
        node.next = tempnode;
        countToNode.put(node.count + 1, tempnode);
    }

    private void createPrevNode(Node node) {
        Node tempnode = new Node(node.count - 1, node, node.prev);
        node.prev.next = tempnode;
        node.prev = tempnode;
        countToNode.put(node.count - 1, tempnode);
    }

    private void removeNodeIfEmpty(Node node) {
        if (node.values.isEmpty()) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            countToNode.remove(node.count);
        }
    }

    public String getMaxKey() {
        if(head.next == tail){
            return "";
        }
        return tail.prev.values.iterator().next();
    }

    public String getMinKey() {
         if(head.next == tail){
            return "";
        }
        return head.next.values.iterator().next();
    }

    public static void main(String[] args) {
        AllInOne ds = new AllInOne();

        ds.inc("hello");
        ds.inc("hello");

        System.out.println(ds.getMaxKey());
        // Expected: hello

        System.out.println(ds.getMinKey());
        // Expected: hello

        ds.inc("leet");

        System.out.println(ds.getMaxKey());
        // Expected: hello

        System.out.println(ds.getMinKey());
        // Expected: leet

        ds.dec("hello");

        System.out.println(ds.getMaxKey());
        // Expected: hello OR leet

        System.out.println(ds.getMinKey());
        // Expected: hello OR leet

        ds.dec("hello");
        System.out.println(ds.getMaxKey());
        // Expected: leet

        ds.dec("leet");
        System.out.println(ds.getMinKey());
        // Expected: ""
    }
}
