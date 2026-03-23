package 链表;

//19. 删除链表的倒数第 N 个结点
public class LeetCode_Hop_29 {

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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode sen = new ListNode(0 , head);
        ListNode first = sen ,second = sen;
        for (int i = 0; i < n; i++) {
            first = first.next;
        }
        while (first.next != null){
            first = first.next;
            second = second.next;
        }
        second.next = second.next.next;
        return sen.next;
    }

    static void main() {
        ListNode node = new ListNode(1);
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);
        System.out.println(new LeetCode_Hop_29().removeNthFromEnd(node, 2));
    }
}