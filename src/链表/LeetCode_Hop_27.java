package 链表;
//21. 合并两个有序链表
public class LeetCode_Hop_27 {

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


    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null) return list2;
        if(list2 == null) return list1;

        ListNode head ,n ,i;
        if (list1.val < list2.val){
            head = list1;
            list1 = list1.next;
        }else{
            head = list2;
            list2 = list2.next;
        }
        n = head;
        n.next = null;
        i = head;

        while (list1 != null && list2 != null){
            if (list1.val < list2.val){
                n = list1;
                list1 = list1.next;
            }else{
                n = list2;
                list2 = list2.next;
            }
            i.next = n;
            n.next = null;
            i = n;
        }

        if (list1 == null)
            i.next = list2;
        else
            i.next = list1;

        return head;
    }

    static void main() {
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(2);
        list1.next.next = new ListNode(4);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        System.out.println(new LeetCode_Hop_27().mergeTwoLists(list1, list2));
    }

}
