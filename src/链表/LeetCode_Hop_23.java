package 链表;

//206. 反转链表
public class LeetCode_Hop_23 {


    public static class ListNode {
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

    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode p1 = head, p2 = p1.next, p3 = p2.next;
        p1.next = null;
        while (p3 != null){
            p2.next = null;
            p2.next = p1;
            p1 = p2;
            p2 = p3;
            p3 = p3.next;

        }
        p2.next = p1;
        return p2;
    }

    static void main() {

    }
}
