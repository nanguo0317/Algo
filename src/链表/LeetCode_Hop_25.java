package 链表;

//141. 环形链表
public class LeetCode_Hop_25 {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    //快慢指针
    public boolean hasCycle(ListNode head) {
        if(head == null) return false;
        ListNode fast = head.next ,slow = head;
        while (fast != null && fast.next != null){
            if(fast == slow)
                return true;

            fast = fast.next.next;
            slow = slow.next;
        }
        return false;
    }
    //修改了链表
    public boolean hasCycle1(ListNode head) {
        ListNode p = head;
        while (p != null){
            if(p.val == Integer.MAX_VALUE)
                return true;
            p.val = Integer.MAX_VALUE;
            p = p.next;
        }
        return false;
    }

}
