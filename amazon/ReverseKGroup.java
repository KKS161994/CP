import java.util.List;

import org.w3c.dom.Node;

public class ReverseKGroup {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        // Your implementation

        ListNode newHead = new ListNode(-1);
        ListNode result = null;
        ListNode tempHead = head;
        ListNode tempIterator = head;
        ListNode tempTail = newHead;
        ListNode snapTempIterator = null;
        int i = 1; 
        while(tempHead!=null){
            snapTempIterator = tempIterator;
            for(i=1;i<=k&&tempIterator!=null;i++){
                tempIterator=tempIterator.next;
            }

            if(i!=k+1) {
                tempTail.next =snapTempIterator;
                return newHead.next;
            }
            
            tempHead = tempIterator;
            tempIterator = snapTempIterator;
            result = null;
            while(tempIterator!=tempHead){
                ListNode temporary = tempIterator.next;
                tempIterator.next = result;
                result = tempIterator;
                tempIterator = temporary;
            }
            tempTail.next = result;
            tempTail = snapTempIterator;
        }

        return newHead.next;
    }

    static ListNode build(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        for (int value : values) {
            curr.next = new ListNode(value);
            curr = curr.next;
        }
        return dummy.next;
    }

    static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ReverseKGroup s = new ReverseKGroup();

        print(s.reverseKGroup(
            build(1, 2, 3, 4, 5), 2
        )); // 2 -> 1 -> 4 -> 3 -> 5

        print(s.reverseKGroup(
            build(1, 2, 3, 4, 5), 3
        )); // 3 -> 2 -> 1 -> 4 -> 5

        print(s.reverseKGroup(
            build(1, 2, 3), 1
        )); // 1 -> 2 -> 3

        print(s.reverseKGroup(
            build(1, 2, 3, 4), 4
        )); // 4 -> 3 -> 2 -> 1

        print(s.reverseKGroup(
            build(1, 2, 3, 4, 5), 4
        )); // 4 -> 3 -> 2 -> 1 -> 5
    }
}
