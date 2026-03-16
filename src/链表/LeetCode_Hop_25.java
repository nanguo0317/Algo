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


    public boolean hasCycle(ListNode head) {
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
