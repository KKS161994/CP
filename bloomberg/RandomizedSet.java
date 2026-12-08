import java.util.*;

public class RandomizedSet {

    static class Node {
        Node prev, next;
        int val;

        Node(int val, Node prev, Node next) {
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    private final Node head, tail;
    private final Random random;
    private final Map<Integer, Node> counterToNode;
    private final Map<Integer, Integer> valueToCounter;
    private Node temp;
    private int counter = 0;

    public RandomizedSet() {
        head = new Node(-1, null, null);
        tail = new Node(-1, null, null);
        head.next = tail;
        tail.prev = head;
        counterToNode = new HashMap<>();
        random = new Random();
        valueToCounter = new HashMap<>();
    }

    public boolean insert(int val) {
        if (valueToCounter.containsKey(val))
            return false;
        temp = new Node(val, null, tail);
        tail.prev.next = temp;
        temp.prev = tail.prev;
        tail.prev = temp;
        counterToNode.put(counter, temp);
        valueToCounter.put(val, counter++);
        return true;
    }

    public boolean remove(int val) {
        if (!valueToCounter.containsKey(val))
            return false;
        int counter = valueToCounter.get(val);
        int oldCounter = valueToCounter.size() - 1;
        temp = counterToNode.get(counter);
        valueToCounter.remove(val);

        if (temp.next == tail) {

            replaceLastNode(temp);
            counterToNode.remove(counter);
            return true;
        }

        Node exchangeNode = tail.prev;
        temp.val = exchangeNode.val;
        valueToCounter.put(temp.val, counter);
        counterToNode.remove(oldCounter);
        replaceLastNode(exchangeNode);
        counter--;
        return true;
    }

    private void replaceLastNode(Node exchangeNode) {
        exchangeNode.prev.next = tail;
        tail.prev = exchangeNode.prev;
    }

    public int getRandom() {
        if(valueToCounter.size()==0) return -1;
        int random = getRandom(valueToCounter.size());
        return counterToNode.get(random).val;
    }

    public int getRandom(int n) {
        return random.nextInt(n);
    }

    public static void main(String[] args) {
        RandomizedSet set = new RandomizedSet();

        System.out.println(set.insert(1));
        // true

        System.out.println(set.remove(2));
        // false

        System.out.println(set.insert(2));
        // true

        System.out.println(set.getRandom());
        // 1 or 2

        System.out.println(set.remove(1));
        // true

        System.out.println(set.insert(2));
        // false

        System.out.println(set.getRandom());
        // 2

        System.out.println(set.insert(3));
        // true

        System.out.println(set.insert(4));
        // true

        System.out.println(set.remove(3));
        // true

        System.out.println(set.remove(3));
        // false

        System.out.println(set.getRandom());
        // 2 or 4

        System.out.println(set.remove(2));
        // true

        System.out.println(set.getRandom());
        // 4

        System.out.println(set.remove(4));
        // true

        System.out.println(set.insert(-1));
        // true

        System.out.println(set.getRandom());
        // -1
    }
}