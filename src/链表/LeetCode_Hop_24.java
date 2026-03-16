package 链表;
//234. 回文链表
public class LeetCode_Hop_24 {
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
    public boolean isPalindrome(ListNode head) {
        //快慢指针找中间节点
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode head2 = reverseList(slow);

        while (head2 != null){
            if(head.val != head2.val)
                return false;
            head2 = head2.next;
            head = head.next;
        }
        return true;
    }

    //LeetCode_Hop_23  206. 反转链表
    private ListNode reverseList(ListNode head) {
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
}
