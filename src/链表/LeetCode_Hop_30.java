package 链表;

//24. 两两交换链表中的节点
public class LeetCode_Hop_30 {

    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

    }

    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0,head);
        ListNode node1 = dummy;
        ListNode node2 = head;
        while (node2 != null && node2.next != null){
            node1.next = node2.next;
            node2.next = node2.next.next;
            node1.next.next = node2;

            node1 = node2;
            node2 = node2.next;
        }
        return dummy.next;
    }

}
