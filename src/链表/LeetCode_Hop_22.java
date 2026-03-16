package 链表;

//160.相交链表
public class LeetCode_Hop_22 {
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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode p1 = headA, p2 = headB;
        boolean tag = false;
        while (p1 != p2) {
            if (p1.next == null){
                if(tag)
                    return null;
                p1 = headB;
                tag = true;
            }
            else p1 = p1.next;

            if (p2.next == null) p2 = headA;
            else p2 = p2.next;
        }
        return p1;
    }

    static void main() {
        LeetCode_Hop_22 solution = new LeetCode_Hop_22();
        // ========== 测试用例1：有相交节点（示例1） ==========
        // 构建相交部分：8 -> 4 -> 5
        ListNode intersectNode1 = new ListNode(8);
        intersectNode1.next = new ListNode(4);
        intersectNode1.next.next = new ListNode(5);
        // 链表A：4 -> 1 -> 8 -> 4 -> 5
        ListNode headA1 = new ListNode(4);
        headA1.next = new ListNode(1);
        headA1.next.next = intersectNode1;
        // 链表B：5 -> 6 -> 1 -> 8 -> 4 -> 5
        ListNode headB1 = new ListNode(5);
        headB1.next = new ListNode(6);
        headB1.next.next = new ListNode(1);
        headB1.next.next.next = intersectNode1;
        // 执行测试
        ListNode result1 = solution.getIntersectionNode(headA1, headB1);
        System.out.println("测试用例1结果：" + (result1 == null ? "无相交节点" : "Intersected at '" + result1.val + "'"));

        // ========== 测试用例2：有相交节点（示例2） ==========
        // 构建相交部分：2 -> 4
        ListNode intersectNode2 = new ListNode(2);
        intersectNode2.next = new ListNode(4);
        // 链表A：1 -> 9 -> 1 -> 2 -> 4
        ListNode headA2 = new ListNode(1);
        headA2.next = new ListNode(9);
        headA2.next.next = new ListNode(1);
        headA2.next.next.next = intersectNode2;
        // 链表B：3 -> 2 -> 4
        ListNode headB2 = new ListNode(3);
        headB2.next = intersectNode2;
        // 执行测试
        ListNode result2 = solution.getIntersectionNode(headA2, headB2);
        System.out.println("测试用例2结果：" + (result2 == null ? "无相交节点" : "Intersected at '" + result2.val + "'"));

        // ========== 测试用例3：无相交节点（示例3） ==========
        // 链表A：2 -> 6 -> 4
        ListNode headA3 = new ListNode(2);
        headA3.next = new ListNode(6);
        headA3.next.next = new ListNode(4);
        // 链表B：1 -> 5
        ListNode headB3 = new ListNode(1);
        headB3.next = new ListNode(5);
        // 执行测试
        ListNode result3 = solution.getIntersectionNode(headA3, headB3);
        System.out.println("测试用例3结果：" + (result3 == null ? "无相交节点" : "Intersected at '" + result3.val + "'"));
    }

}