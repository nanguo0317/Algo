package 链表;

//2. 两数相加
public class LeetCode_Hop_28 {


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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head , i;
        int carry = 0;

        i = new ListNode((l1.val + l2.val) % 10);
        if (l1.val + l2.val > 9)
            carry = 1;
        l1 = l1.next;
        l2 = l2.next;
        head = i;

        while (l1 != null && l2 != null) {
            int num = l1.val + l2.val + carry;
            i.next = new ListNode(num % 10);
            i = i.next;
            l1 = l1.next;
            l2 = l2.next;

            if (num > 9)
                carry = 1;
            else
                carry = 0;
        }
        if(l1 != null) i.next = l1;
        if(l2 != null) i.next = l2;
        while (carry == 1){
            if(i.next == null) {
                i.next = new ListNode(1);
                break;
            }
            i = i.next;
            if(i.val == 9){
                i.val = 0;
            }else {
                i.val++;
                break;
            }
        }
        return head;
    }

    static void main() {
        ListNode list1 = new ListNode(9);
        list1.next = new ListNode(9);
        list1.next.next = new ListNode(9);

        ListNode list2 = new ListNode(9);
        list2.next = new ListNode(9);
        list2.next.next = new ListNode(9);
        list2.next.next.next = new ListNode(9);

        System.out.println(new LeetCode_Hop_28().addTwoNumbers(list1,list2));
    }

}
